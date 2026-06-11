package common;

import dao.InventoryUtils;
import java.io.File;
import javax.swing.JOptionPane;

public class OpenPDF {

    public static void openById(String id) {
        try {
            if ((new File(InventoryUtils.billPath + id + ".pdf")).exists()) {
                Process p = Runtime
                        .getRuntime()
                        .exec("rundll32 url.dll,FileProtocolHandler "+InventoryUtils.billPath + "" + id + ".pdf");
            } else {
                JOptionPane.showMessageDialog(null, "file is not Exist");
            }
        } catch (Exception e) {
            JOptionPane.showConfirmDialog(null, e);
        }
    }
}
