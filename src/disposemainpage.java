/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author GocotanoRDH
 */
public class disposemainpage {
        private mainpage mainpage;

    public disposemainpage(mainpage mainpage) {
        this.mainpage = mainpage;
    }
    
    public void disposemainpage() {
           if (mainpage != null) {
            mainpage.dispose();
        }
    }
    
}

