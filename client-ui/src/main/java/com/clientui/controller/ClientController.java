package com.clientui.controller;

import com.clientui.beans.CommandeBean;
import com.clientui.beans.ProductBean;
import com.clientui.proxies.CommandeProxy;
import com.clientui.proxies.ProduitsProxy;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Date;
import java.util.List;

@Controller
public class ClientController {
    private final ProduitsProxy produitsProxy;
    private final CommandeProxy commandeProxy;

    public ClientController(ProduitsProxy produitsProxy, CommandeProxy commandeProxy) {
        this.produitsProxy = produitsProxy;
        this.commandeProxy = commandeProxy;
    }

    @GetMapping("/")
    public String accueil(Model model) {
        List<ProductBean> produits =  produitsProxy.listeDesProduits();

        model.addAttribute("produits", produits);
        return "accueil";
    }

    @GetMapping("/details-produit/{id}")
    public String detail(Model model, @PathVariable int id) {
        ProductBean produit =  produitsProxy.recupererUnProduit(id);

        model.addAttribute("produit", produit);
        return "detail";
    }

    @GetMapping("/details-produit/commander/{id}")
    public String commander(Model model, @PathVariable int id) {
        CommandeBean toSave = new CommandeBean();
        toSave.setDateCommande(new Date());
        toSave.setProductId(id);
        toSave.setCommandePayee(false);
        toSave.setQuantite(1);
        CommandeBean commande = commandeProxy.ajouterCommande(toSave);

        model.addAttribute("commande", commande);
        return "commande";
    }
}
