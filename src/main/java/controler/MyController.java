package controler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;


@Controller
public class MyController {

    @Autowired
    WypozyczenieRepository wypozyczenieRepository;
    @Autowired
    GraRepository graRepository;
    @Autowired
    KlientRepository klientRepository;

    @Autowired
    WydawcaRepository wydawcaRepository;
    @Autowired
    WydarzenieRepository wydarzenieRepository;


//######################################################################################################################
//######################################################################################################################
//######################################################################################################################

    @RequestMapping("/wypozycz")
    public String wypozycz(Model model)
    {

        Wypozyczenie wypozyczenie = new Wypozyczenie();
        List<Klient> klientList =  klientRepository.findAll();
        List<Gra> graList = graRepository.findByWypozyczonaIsFalseAndUsunIsFalse();

        model.addAttribute("klientList",klientList); //Dodanie obiektu do pamieci lokalnej modelu
        model.addAttribute("graList",graList); //Dodanie obiektu do pamieci lokalnej modelu
        model.addAttribute("wypozyczenie", wypozyczenie);
        return "addform_wypozyczenie";
    }
    
    @RequestMapping(value = "/wypozycz", method = RequestMethod.POST)
    public String wypozycz(Model model,Wypozyczenie wypozyczenie)
    {
        String data = java.time.LocalDate.now().toString();
        int klient = wypozyczenie.getId_klienta();
        String gra = wypozyczenie.getNazwa_gry();
        Long id = wypozyczenie.getId();

        graRepository.wypoczyczGre(id);
        wypozyczenieRepository.save(new Wypozyczenie(data,klient,gra));

        return "viewmessage";
    }

    //-------------------------------------------------------------------
    @RequestMapping("/oddaj")
    public String oddaj(Model model)
    {
        Wypozyczenie wypozyczenie = new Wypozyczenie();
        List<Wypozyczenie> wypozyczenieList =  wypozyczenieRepository.findByDoddanaIsNull();

        model.addAttribute("wypozyczenieList",wypozyczenieList); //Dodanie obiektu do pamieci lokalnej modelu
        model.addAttribute("wypozyczenie", wypozyczenie);
        return "editform_wypozyczenie";
    }

    @RequestMapping(value = "/oddaj", method = RequestMethod.POST)
    public String oddaj(Model model,Wypozyczenie wypozyczenie)
    {
        String data = java.time.LocalDate.now().toString();
        Long id = wypozyczenie.getId();
        String gra = wypozyczenie.getNazwa_gry();

        graRepository.zwrocGre(id);
        wypozyczenieRepository.oddajGre(id, data);


        return "redirect:/print_all_wypozyczenia";
    }
//######################################################################################################################
//######################################################################################################################
//######################################################################################################################

    @GetMapping({"/print_all_gry"})
    public ModelAndView getAllGry() {
        ModelAndView mav = new ModelAndView("printform_gry");
        mav.addObject("gra", graRepository.findByUsunIsFalse());
        return mav;
    }

    @GetMapping("/addGra")
    public ModelAndView addGra() {
        ModelAndView mav = new ModelAndView("addform_gra");
        Gra newGra = new Gra();
        mav.addObject("wydawca", wydawcaRepository.findByUsunIsFalse());
        mav.addObject("gra", newGra);
        return mav;
    }

    @PostMapping("/saveGra")
    public String saveGra(@ModelAttribute Gra gra) {
        graRepository.save(gra);
        return "redirect:/print_all_gry";
    }

    @GetMapping("/updateGra")
    public ModelAndView updateGra(@RequestParam Long id) {
        ModelAndView mav = new ModelAndView("addform_gra");
        Gra gra = graRepository.findById(id).get();
        mav.addObject("gra", gra);
        return mav;
    }

    @GetMapping("/deleteGra")
    public String deleteGra(@RequestParam Long id) {
        graRepository.usunGre(id);
        return "redirect:/print_all_gry";
    }

//######################################################################################################################

    @GetMapping({"/print_all_klienci"})
    public ModelAndView getAllKlienci() {
        ModelAndView mav = new ModelAndView("printform_klienci");
        mav.addObject("klient", klientRepository.findByUsunIsFalse());
        return mav;
    }

    @GetMapping("/addKlient")
    public ModelAndView addKlient() {
        ModelAndView mav = new ModelAndView("addform_klient");
        Klient newKlient = new Klient();
        mav.addObject("klient", newKlient);
        return mav;
    }

    @PostMapping("/saveKlient")
    public String saveKlient(@ModelAttribute Klient klient) {
        klientRepository.save(klient);
        return "redirect:/print_all_klienci";
    }

    @GetMapping("/updateKlient")
    public ModelAndView updateKlient(@RequestParam Long id) {
        ModelAndView mav = new ModelAndView("addform_klient");
        Klient klient = klientRepository.findById(id).get();
        mav.addObject("klient", klient);
        return mav;
    }

    @GetMapping("/deleteKlient")
    public String deleteKlient(@RequestParam Long id) {
        klientRepository.usunKlienta(id);
        return "redirect:/print_all_klienci";
    }

//######################################################################################################################

    @GetMapping({"/print_all_wydarzenia"})
    public ModelAndView getAllWydarzenia() {
        ModelAndView mav = new ModelAndView("printform_wydarzenia");
        mav.addObject("wydarzenie", wydarzenieRepository.findByUsunIsFalse());
        return mav;
    }

    @GetMapping("/addWydarzenie")
    public ModelAndView addWydarzenie() {
        ModelAndView mav = new ModelAndView("addform_wydarzenie");
        Wydarzenie newWydarzenie = new Wydarzenie();
        mav.addObject("wydarzenie", newWydarzenie);
        return mav;
    }

    @PostMapping("/saveWydarzenie")
    public String saveWydarzenie(@ModelAttribute Wydarzenie wydarzenie) {
        wydarzenieRepository.save(wydarzenie);
        return "redirect:/print_all_wydarzenia";
    }

    @GetMapping("/updateWydarzenie")
    public ModelAndView updateWydarzenie(@RequestParam Long id) {
        ModelAndView mav = new ModelAndView("addform_wydarzenie");
        Wydarzenie wydarzenie = wydarzenieRepository.findById(id).get();
        mav.addObject("wydarzenie", wydarzenie);
        return mav;
    }

    @GetMapping("/deleteWydarzenie")
    public String deleteWydarzenie(@RequestParam Long id) {
        wydarzenieRepository.usunWydarzenie(id);
        return "redirect:/print_all_wydarzenia";
    }

//######################################################################################################################


    @GetMapping({"/print_all_wydawcy"})
    public ModelAndView getAllWydawcy() {
        ModelAndView mav = new ModelAndView("printform_wydawcy");
        mav.addObject("wydawca", wydawcaRepository.findByUsunIsFalse());
        return mav;
    }

    @GetMapping("/addWydawca")
    public ModelAndView addWydawca() {
        ModelAndView mav = new ModelAndView("addform_wydawca");
        Wydawca newWydawca = new Wydawca();
        mav.addObject("wydawca", newWydawca);
        return mav;
    }

    @PostMapping("/saveWydawca")
    public String saveWydawca(@ModelAttribute Wydawca wydawca) {
        wydawcaRepository.save(wydawca);
        return "redirect:/print_all_wydawcy";
    }

    @GetMapping("/updateWydawca")
    public ModelAndView updateWydawca(@RequestParam Long id) {
        ModelAndView mav = new ModelAndView("addform_wydawca");
        Wydawca wydawca = wydawcaRepository.findById(id).get();
        mav.addObject("wydawca", wydawca);
        return mav;
    }

    @GetMapping("/deleteWydawca")
    public String deleteWydawca(@RequestParam Long id) {
        wydawcaRepository.usunWydawce(id);
        return "redirect:/print_all_wydawcy";
    }

//######################################################################################################################


    @GetMapping({"/print_all_wypozyczenia"})
    public ModelAndView getAllWypozyczenia() {
        ModelAndView mav = new ModelAndView("printform_wypozyczenia");
        mav.addObject("wypozyczenie", wypozyczenieRepository.findByUsunIsFalse());
        return mav;
    }

    @GetMapping("/addWypozyczenia")
    public ModelAndView addWypozyczenie() {
        ModelAndView mav = new ModelAndView("addform_wypozyczenie");
        Wypozyczenie newWypozyczenie = new Wypozyczenie();
        List<Klient> klientList =  klientRepository.findAll();
        List<Gra> graList = graRepository.findByWypozyczonaIsFalseAndUsunIsFalse();

        mav.addObject("klientList",klientList); //Dodanie obiektu do pamieci lokalnej modelu
        mav.addObject("graList",graList); //Dodanie obiektu do pamieci lokalnej modelu
        mav.addObject("wypozyczenie", newWypozyczenie);
        return mav;
    }

    @PostMapping("/saveWypozyczenie")
    public String saveWypozyczenie(@ModelAttribute Wypozyczenie wypozyczenie) {
        wypozyczenieRepository.save(wypozyczenie);
        return "redirect:/print_all_wypozyczenia";
    }

    @GetMapping("/updateWypozyczenie")
    public ModelAndView updateWypozyczenia(@RequestParam Long id) {
        ModelAndView mav = new ModelAndView("addform_wypozyczenie");
        Wypozyczenie wypozyczenie = wypozyczenieRepository.findById(id).get();
        List<Klient> klientList =  klientRepository.findAll();
        List<Gra> graList = graRepository.findByWypozyczonaIsFalseAndUsunIsFalse();

        mav.addObject("klientList",klientList); //Dodanie obiektu do pamieci lokalnej modelu
        mav.addObject("graList",graList); //Dodanie obiektu do pamieci lokalnej modelu
        mav.addObject("wypozyczenie", wypozyczenie);
        return mav;
    }

    @GetMapping("/deleteWypozyczenie")
    public String deleteWypozyczenie(@RequestParam Long id) {
        wypozyczenieRepository.usunWypozyczenie(id);
        return "redirect:/print_all_wypozyczenia";
    }

//######################################################################################################################
//######################################################################################################################
//######################################################################################################################

    //-------------------------------------------------------------------

    //Obsluga bledow

    @ExceptionHandler
    public String handlerException(Model model,Exception exception)
    {
        String message = exception.getMessage();
        model.addAttribute("errormessage", message);
        return "errorpage";
    }
}

        