package com.tiamex.visitorTracking.view.main;

import com.tiamex.visitorTracking.view.main.admin.MainPanel;
import com.tiamex.visitorTracking.view.admin.AdminDlg;
import com.tiamex.visitorTracking.view.admin.appointment.AppointmentDlg;
import com.tiamex.visitorTracking.view.admin.badge.BadgeDlg;
import com.tiamex.visitorTracking.view.admin.blackList.BlackListDlg;
import com.tiamex.visitorTracking.view.admin.checkPoint.CheckPointDlg;
import com.tiamex.visitorTracking.view.admin.company.CompanyDlg;
import com.tiamex.visitorTracking.view.admin.credential.CredentialDlg;
import com.tiamex.visitorTracking.view.admin.device.DeviceDlg;
import com.tiamex.visitorTracking.view.admin.distributor.DistributorDlg;
import com.tiamex.visitorTracking.view.admin.host.HostDlg;
import com.tiamex.visitorTracking.view.admin.location.LocationDlg;
import com.tiamex.visitorTracking.view.admin.user.UserDlg;
import com.tiamex.visitorTracking.view.admin.visitor.VisitorDlg;
import com.tiamex.visitorTracking.view.main.host.MainPanelHost;
import com.tiamex.visitorTracking.view.report.ReportCheckIn;
import com.tiamex.visitorTracking.view.report.ReportCheckOut;
import com.tiamex.visitorTracking.view.report.ReportCheckPoints;

/** @author cerimice **/
/** @company tiamex **/

public class FactoryView{
    
    private Object windowComponente;
    public void setWindowComponente(Object value){windowComponente = value;}
    public Object getWindowComponente(){return windowComponente;}
    
    private MainPanel mainPanel;
    public MainPanel getMainPanel(){
        if(mainPanel == null){mainPanel = new MainPanel();}
        return mainPanel;
    }
    
    private MainPanelHost mainPanelHost;
    public MainPanelHost getMainPanelHost(){
        if(mainPanelHost == null){mainPanelHost = new MainPanelHost();}
        return mainPanelHost;
    }
    
    private AdminDlg adminDlg;
    public AdminDlg getAdminDlg(){
        if(adminDlg == null){adminDlg = new AdminDlg();}
        return adminDlg;
    }
    
    private UserDlg userDlg;
    public UserDlg getUserDlg(){
        if(userDlg == null){userDlg = new UserDlg();}
        userDlg.updateDlg();
        return userDlg;
    }
    
    private LocationDlg locationDlg;
    public LocationDlg getLocationDlg(){
        if(locationDlg == null){locationDlg = new LocationDlg();}
        locationDlg.updateDlg();
        return locationDlg;
    }
    
    private CheckPointDlg checkPointDlg;
    public CheckPointDlg getCheckPointDlg(){
        if(checkPointDlg == null){checkPointDlg = new CheckPointDlg();}
        checkPointDlg.updateDlg();
        return checkPointDlg;
    }
    
    private HostDlg hostDlg;
    public HostDlg getHostDlg(){
        if(hostDlg == null){hostDlg = new HostDlg();}
        hostDlg.updateDlg();
        return hostDlg;
    }
    
    private DeviceDlg deviceDlg;
    public DeviceDlg getDeviceDlg(){
        if(deviceDlg == null){deviceDlg = new DeviceDlg();}
        deviceDlg.updateDlg();
        return deviceDlg;
    }
    
    private BlackListDlg blackListDlg;
    public BlackListDlg getBlackListDlg(){
        if(blackListDlg == null){blackListDlg = new BlackListDlg();}
        blackListDlg.updateDlg();
        return blackListDlg;
    }
    
    private BadgeDlg badgeDlg;
    public BadgeDlg getBadgeDlg(){
        if(badgeDlg == null){badgeDlg = new BadgeDlg();}
        badgeDlg.updateDlg();
        return badgeDlg;
    }
    
    private AppointmentDlg appointmentDlg;
    public AppointmentDlg getAppointmentDlg(){
        if(appointmentDlg == null){appointmentDlg = new AppointmentDlg();}
        appointmentDlg.updateDlg();
        return appointmentDlg;
    }    
    
    private VisitorDlg visitorDlg;
    public VisitorDlg getVisitorDlg(){
        if(visitorDlg == null){visitorDlg = new VisitorDlg();}
        visitorDlg.updateDlg();
        return visitorDlg;
    }
    
    private CompanyDlg companyDlg;
    public CompanyDlg getCompanyDlg(){
        if(companyDlg == null){companyDlg = new CompanyDlg();}
        companyDlg.updateDlg();
        return companyDlg;
    }
    
    private DistributorDlg distributorDlg;
    public DistributorDlg getDistributorDlg(){
        if(distributorDlg == null){distributorDlg = new DistributorDlg();}
        distributorDlg.updateDlg();
        return distributorDlg;
    }
    
    private ReportCheckIn reportCheckIn;
    public ReportCheckIn getReportCheckIn(){
        if(reportCheckIn == null){reportCheckIn = new ReportCheckIn();}
        reportCheckIn.updateDlg();
        return reportCheckIn;
    }
    
    private ReportCheckOut reportCheckOut;
    public ReportCheckOut getReportCheckOut(){
        if(reportCheckOut == null){reportCheckOut = new ReportCheckOut();}
        reportCheckOut.updateDlg();
        return reportCheckOut;
    }
    
    private ReportCheckPoints reportCheckPoints;
    public ReportCheckPoints getReportCheckPoints(){
        if(reportCheckPoints == null){reportCheckPoints = new ReportCheckPoints();}
        reportCheckPoints.updateDlg();
        return reportCheckPoints;
    }
    
    private CredentialDlg credentialDlg;
    public CredentialDlg getCredentialDlg(){
        if(credentialDlg == null){credentialDlg = new CredentialDlg();}
        credentialDlg.updateDlg();
        return credentialDlg;
    }
}
