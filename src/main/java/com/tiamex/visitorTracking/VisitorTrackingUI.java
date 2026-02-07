package com.tiamex.visitorTracking;

import com.tiamex.visitorTracking.controller.ControllerAccessLog;
import com.tiamex.visitorTracking.controller.ControllerAccessLogAttachment;
import com.tiamex.visitorTracking.controller.ControllerAppointment;
import com.tiamex.visitorTracking.controller.ControllerBadge;
import com.tiamex.visitorTracking.controller.ControllerBlackList;
import com.tiamex.visitorTracking.controller.ControllerCheckPoint;
import com.tiamex.visitorTracking.controller.ControllerCheckPointRecord;
import com.tiamex.visitorTracking.controller.ControllerCompany;
import com.tiamex.visitorTracking.controller.ControllerCompanyContract;
import com.tiamex.visitorTracking.controller.ControllerCompanyContractNote;
import com.tiamex.visitorTracking.controller.ControllerCompanyCustomfield;
import com.tiamex.visitorTracking.controller.ControllerCompanyCustomfieldVisitor;
import com.tiamex.visitorTracking.controller.ControllerCompanyMailing;
import com.tiamex.visitorTracking.controller.ControllerCompanyMessageSMS;
import com.tiamex.visitorTracking.controller.ControllerCompanyNote;
import com.tiamex.visitorTracking.controller.ControllerConfiguration;
import com.tiamex.visitorTracking.controller.ControllerContractType;
import com.tiamex.visitorTracking.controller.ControllerCountry;
import com.tiamex.visitorTracking.controller.ControllerCredential;
import com.tiamex.visitorTracking.controller.ControllerDevice;
import com.tiamex.visitorTracking.controller.ControllerDistributor;
import com.tiamex.visitorTracking.controller.ControllerHost;
import com.tiamex.visitorTracking.controller.ControllerHostAcceptEula;
import com.tiamex.visitorTracking.controller.ControllerHostAccessLog;
import com.tiamex.visitorTracking.controller.ControllerLanguage;
import com.tiamex.visitorTracking.controller.ControllerLocation;
import com.tiamex.visitorTracking.controller.ControllerState;
import com.tiamex.visitorTracking.controller.ControllerUser;
import com.tiamex.visitorTracking.controller.ControllerUserAcceptEula;
import com.tiamex.visitorTracking.controller.ControllerUserAccessLog;
import com.tiamex.visitorTracking.controller.ControllerUserGroup;
import com.tiamex.visitorTracking.controller.ControllerVisitor;
import com.tiamex.visitorTracking.persistence.model.Company;
import com.tiamex.visitorTracking.persistence.model.Configuration;
import com.tiamex.visitorTracking.persistence.model.ContractType;
import com.tiamex.visitorTracking.persistence.model.Host;
import com.tiamex.visitorTracking.persistence.model.User;
import com.tiamex.visitorTracking.utils.Utils;
import com.tiamex.visitorTracking.view.main.FactoryView;
import com.tiamex.visitorTracking.view.main.admin.LoginDlg;
import com.tiamex.visitorTracking.view.main.host.LoginHostDlg;
import com.tiamex.visitorTracking.view.utils.Element;
import com.vaadin.annotations.PreserveOnRefresh;
import com.vaadin.annotations.Theme;
import com.vaadin.annotations.VaadinServletConfiguration;
import com.vaadin.annotations.Viewport;
import com.vaadin.server.VaadinRequest;
import com.vaadin.server.VaadinService;
import com.vaadin.server.VaadinServlet;
import com.vaadin.spring.annotation.SpringUI;
import com.vaadin.ui.UI;
import java.util.Properties;
import java.util.logging.Logger;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;

/** @author cerimice **/

@SpringUI
@PreserveOnRefresh
@Viewport("width=device-width, initial-scale=1")
@Theme("visitorTrackingTheme")
public class VisitorTrackingUI extends UI{
    @Autowired @Getter private ControllerHost controllerHost;
    @Autowired @Getter private ControllerUser controllerUser;
    @Autowired @Getter private ControllerBadge controllerBadge;
    @Autowired @Getter private ControllerState controllerState;
    @Autowired @Getter private ControllerDevice controllerDevice;
    @Autowired @Getter private ControllerCompany controllerCompany;
    @Autowired @Getter private ControllerCountry controllerCountry;
    @Autowired @Getter private ControllerVisitor controllerVisitor;
    @Autowired @Getter private ControllerLanguage controllerLanguage;
    @Autowired @Getter private ControllerLocation controllerLocation;
    @Autowired @Getter private ControllerBlackList controllerBlackList;
    @Autowired @Getter private ControllerAccessLog controllerAccessLog;
    @Autowired @Getter private ControllerUserGroup controllerUserGroup;
    @Autowired @Getter private ControllerCredential controllerCredential;
    @Autowired @Getter private ControllerCheckPoint controllerCheckPoint;
    @Autowired @Getter private ControllerDistributor controllerDistributor;
    @Autowired @Getter private ControllerCompanyNote controllerCompanyNote;
    @Autowired @Getter private ControllerAppointment controllerAppointment;
    @Autowired @Getter private ControllerContractType controllerContractType;
    @Autowired @Getter private ControllerHostAccessLog controllerHostAccessLog;
    @Autowired @Getter private ControllerUserAccessLog controllerUserAccessLog;
    @Autowired @Getter private ControllerConfiguration controllerConfiguration;
    @Autowired @Getter private ControllerCompanyMailing controllerCompanyMailing;
    @Autowired @Getter private ControllerUserAcceptEula controllerUserAcceptEula;
    @Autowired @Getter private ControllerHostAcceptEula controllerHostAcceptEula;
    @Autowired @Getter private ControllerCompanyContract controllerCompanyContract;
    @Autowired @Getter private ControllerCheckPointRecord controllerCheckPointRecord;
    @Autowired @Getter private ControllerCompanyMessageSMS controllerCompanyMessageSMS;
    @Autowired @Getter private ControllerCompanyCustomfield controllerCompanyCustomfield;
    @Autowired @Getter private ControllerCompanyContractNote controllerCompanyContractNote;
    @Autowired @Getter private ControllerAccessLogAttachment controllerAccessLogAttachment;
    @Autowired @Getter private ControllerCompanyCustomfieldVisitor controllerCompanyCustomfieldVisitor;
    
    public String getVersion(){return "MPS Visitor 05192021";}
    
    public String getBaseDir(){return VisitorTrackingApplication.getBaseDir();}
    
    public String getURL(){
        //String url = UI.getCurrent().getPage().getLocation().toString();
        String url = "https://";
            url += UI.getCurrent().getPage().getLocation().getHost();
            url += ":";
            url += UI.getCurrent().getPage().getLocation().getPort();
            url += "/";
        return url;
    }
    
    public Cookie getCookie(String name){
        Cookie cookie = null;
        Cookie[] cookies = VaadinService.getCurrentRequest().getCookies();
        for(Cookie aux:cookies){if(aux.getName().equals(name)){cookie = aux;}}
        return cookie;
    }
    
    public void createCookie(String nameCookie, String valueCookie){
        Cookie cookie = new Cookie(nameCookie, valueCookie);
        cookie.setPath("/");
        cookie.setMaxAge(60 * 60 * 24 * 30); // valid for 30 days
        VaadinService.getCurrentResponse().addCookie(cookie);
    }
    
    public void deleteAllCookies(){
        Cookie[] cookies = VaadinService.getCurrentRequest().getCookies();
        for(Cookie cookie:cookies){
            cookie.setPath("/");
            cookie.setMaxAge(0);
            VaadinService.getCurrentResponse().addCookie(cookie);
        }
        UI.getCurrent().getPage().reload();
    }
    
    private FactoryView factoryView;
    public FactoryView getFactoryView(){if(factoryView == null){factoryView = new FactoryView();} return factoryView;}
    
    @Setter @Getter private Configuration configuration;
    @Setter @Getter private Properties language;
    @Setter @Getter private Properties languageUser;
    @Setter @Getter private User user;
    @Setter @Getter private Host host;
    @Setter @Getter private Company company;
    @Setter @Getter private ContractType contractType;
    @Setter @Getter private String timeZone;
    
    @Override
    protected void init(VaadinRequest request){
        try{
            this.setSizeFull();
            this.getUI().getPage().setTitle(Element.getSystemName());
            
            configuration = controllerConfiguration.getRepository().findById(1l).get();
            language = new Properties();
            languageUser = new Properties();
            switch(UI.getCurrent().getPage().getWebBrowser().getLocale().toString().substring(0,2)){
                case "en": language.load(getClass().getResource("/language/enUSA.properties").openStream()); break;
                case "es": language.load(getClass().getResource("/language/esLAT.properties").openStream()); break;
                default: language.load(getClass().getResource("/language/enUSA.properties").openStream()); break;
            }
            
            String cmpn = request.getParameter("cmpn");
            if(cmpn == null){cmpn = "0";}
            long companyId = Long.parseLong(cmpn);
            if(configuration.isProduction()){
                if(companyId >= 1){
                    this.setContent(new LoginHostDlg(controllerCompany.getRepository().getOne(companyId)));
                }else{
                    this.setContent(new LoginDlg());
                }
            }else{
                if(companyId >= 1){
                    this.setContent(new LoginHostDlg(controllerCompany.getRepository().getOne(companyId),"cesar_m85@msn.com","Cerimice1"));
                }else{
                    this.setContent(new LoginDlg(configuration.getUser(),configuration.getPassword()));
                }
            }
        }catch(Exception ex){
            Logger.getLogger(this.getClass().getName()).log(Utils.nivelLoggin(), ex.getMessage());
        }
    }
    
    @WebServlet(urlPatterns = "/*", name = "VisitorTrackingUIServlet", asyncSupported = true)
    @VaadinServletConfiguration(ui = VisitorTrackingUI.class, productionMode = true)
    public static class VisitorTrackingUIServlet extends VaadinServlet{
    }
}
