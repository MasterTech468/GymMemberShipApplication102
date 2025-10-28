
package MembershipFormLibraryClass;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.SoftBevelBorder;
import javax.swing.border.TitledBorder;

public class MembershipForm extends JFrame{
   private JPanel HeadingPnl;
   private JLabel HeadingLbl;
   
   private JPanel ClientDetailsPnl;
   
   private JPanel NamePnl;
   private JLabel NameLbl;
   private JTextField NameTxtFld;
   
   private JPanel SurnamePnl;
   private JLabel SurnameLbl;
   private JTextField SurnameTxtFld;
   
   private JPanel IdNoPnl;
   private JLabel IdNoLbl;
   private JTextField IdNoTxtFld;
   
   private JPanel GenderPnl;
   private JLabel GenderLbl;
   private JComboBox GenderComboBox;
   
   private JPanel ContractOptionsPnl;
   
   private JPanel TypeOfContractPnl;
   private JLabel TypeOfContractLbl;
   
   private JLabel Month_to_monthLbl;
   private JRadioButton Month_to_monthRadioBttn;
   
   private JLabel SixMonthsLbl;
   private JRadioButton SixMonthsRadioBttn;
   
   private JLabel AnnualLbl;
   private JRadioButton AnnualRadioBttn;
   
   private JPanel PersonalTrainerPnl;
   private JLabel PersonalTrainerLbl;
   private JCheckBox personalTrainerChckBox;
   
   private JTextArea CommentsTxtArea;
   private JScrollPane scrollPane;
   
   private JPanel ButtonPnl;
   private JButton RegisterBttn;
   private JButton SearchBttn;
   private JButton UpdateBttn;
   private JButton RemoveBttn;
   private JButton DisplayAllBttn;
   private JButton ClearBttn;
   private JButton ExitBttn;
   
   private JPanel mainPnl;
   private JPanel CombineSections;
    public MembershipForm(){
        setTitle("Gym Membership");
        setSize(700,750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        
        HeadingPnl = new JPanel(new FlowLayout(FlowLayout.CENTER));
        HeadingLbl = new JLabel("Membership Form");
        HeadingLbl.setForeground(Color.BLUE);
        HeadingLbl.setFont(new Font("Arial",Font.BOLD+Font.ITALIC,25));
        HeadingPnl.setBorder(new SoftBevelBorder(BevelBorder.RAISED));
        HeadingPnl.add(HeadingLbl);
        
        ClientDetailsPnl = new JPanel(new GridLayout(4,1,1,1));
        ClientDetailsPnl.setBorder(new TitledBorder(new LineBorder(Color.BLACK,1),"Client details"));
        
        NamePnl = new JPanel(new FlowLayout(FlowLayout.LEFT,15,1));
        NameLbl = new JLabel("Name: ");
        NameTxtFld = new JTextField(20);
        NamePnl.add(NameLbl);
        NamePnl.add(NameTxtFld);
        
        SurnamePnl = new JPanel(new FlowLayout(FlowLayout.LEFT));
        SurnameLbl = new JLabel("Surname: ");
        SurnameTxtFld = new JTextField(20);
        SurnamePnl.add(SurnameLbl);
        SurnamePnl.add(SurnameTxtFld);
        
        IdNoPnl = new JPanel(new FlowLayout(FlowLayout.LEFT,16,1));
        IdNoLbl = new JLabel("Id no: ");
        IdNoTxtFld = new JTextField(20);
        IdNoPnl.add(IdNoLbl);
        IdNoPnl.add(IdNoTxtFld);
        
        GenderPnl = new JPanel(new FlowLayout(FlowLayout.LEFT,10,1));
        GenderLbl = new JLabel("Gender: ");
        GenderComboBox = new JComboBox();
        GenderComboBox.addItem("Male");
        GenderComboBox.addItem("Female");
        GenderPnl.add(GenderLbl);
        GenderPnl.add(GenderComboBox);

         ClientDetailsPnl.add(NamePnl);
          ClientDetailsPnl.add(SurnamePnl);
           ClientDetailsPnl.add(IdNoPnl);
            ClientDetailsPnl.add(GenderPnl);
            
     ContractOptionsPnl = new JPanel(new GridLayout(2,1,1,1)); 
     ContractOptionsPnl.setBorder(new TitledBorder(new LineBorder(Color.BLACK,1),"Contract Options"));
     TypeOfContractPnl = new JPanel(new FlowLayout(FlowLayout.LEFT,0,1));
     TypeOfContractLbl = new JLabel("Type of contract: ");
     
     Month_to_monthRadioBttn = new JRadioButton();
     Month_to_monthLbl = new JLabel("Month-to-month");
     
     SixMonthsRadioBttn = new JRadioButton();
     SixMonthsLbl = new JLabel("Six months");
     
     AnnualRadioBttn = new JRadioButton();
     AnnualLbl = new JLabel("Annual ");
     
     ButtonGroup grp = new ButtonGroup();
     grp.add(Month_to_monthRadioBttn);
     grp.add(SixMonthsRadioBttn);
     grp.add(AnnualRadioBttn);
     
     PersonalTrainerPnl = new JPanel(new FlowLayout(FlowLayout.LEFT,0,1));
     PersonalTrainerLbl = new JLabel("Select the checkbox if you need a personal trainer");
     personalTrainerChckBox = new JCheckBox();
     PersonalTrainerPnl.add(PersonalTrainerLbl);
     PersonalTrainerPnl.add(personalTrainerChckBox);
     
     TypeOfContractPnl.add(TypeOfContractLbl);
     
     TypeOfContractPnl.add(Month_to_monthRadioBttn);
     TypeOfContractPnl.add(Month_to_monthLbl);
     
     TypeOfContractPnl.add(SixMonthsRadioBttn);
     TypeOfContractPnl.add(SixMonthsLbl);
     
     TypeOfContractPnl.add(AnnualRadioBttn);
     TypeOfContractPnl.add(AnnualLbl);
     
     ContractOptionsPnl.add(TypeOfContractPnl);
     ContractOptionsPnl.add(PersonalTrainerPnl);
 
        CommentsTxtArea = new JTextArea(15,50);
        scrollPane = new JScrollPane(CommentsTxtArea,JScrollPane.VERTICAL_SCROLLBAR_ALWAYS
        ,JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        scrollPane.setBorder(new TitledBorder(new LineBorder(Color.BLACK,1),"Members Details"));
         CommentsTxtArea.setEditable(false);
        CombineSections = new JPanel(new GridLayout(2,1,1,1));
        
        CombineSections.add(ClientDetailsPnl);
        CombineSections.add(ContractOptionsPnl);
       
        
        ButtonPnl = new JPanel(new FlowLayout(FlowLayout.LEFT));
        RegisterBttn = new JButton("Apply");
        RegisterBttn.addActionListener(new RegisterBttn () );
        RegisterBttn.setFocusable(false);
        
        SearchBttn = new JButton("Search");
        SearchBttn.addActionListener(new SearchBttn () );
        SearchBttn.setFocusable(false);
        
        UpdateBttn = new JButton("Update");
        UpdateBttn.addActionListener(new UpdateBttn());
        UpdateBttn.setFocusable(false);
        
        RemoveBttn = new JButton("Remove");
        RemoveBttn.addActionListener(new RemoveBttn());
        RemoveBttn.setFocusable(false);
        
        DisplayAllBttn = new JButton("Display All");
        DisplayAllBttn.addActionListener(new DisplayAllBttn());
        DisplayAllBttn.setFocusable(false);
        
        ClearBttn = new JButton("Clear");
        ClearBttn.addActionListener(new ClearFields());
        ClearBttn.setFocusable(false);
        
        ExitBttn = new JButton("Exit");
        ExitBttn.addActionListener(new ExitBttn());
        ExitBttn.setFocusable(false);
        
        
        
        ButtonPnl.add(RegisterBttn);
        ButtonPnl.add(SearchBttn);
        ButtonPnl.add(UpdateBttn);
        ButtonPnl.add(RemoveBttn);
        ButtonPnl.add(DisplayAllBttn);
        ButtonPnl.add(ClearBttn);
        ButtonPnl.add(ExitBttn);
        
       mainPnl = new JPanel(new BorderLayout()); 
       
       mainPnl.add(CombineSections,BorderLayout.NORTH);
       mainPnl.add(scrollPane,BorderLayout.CENTER);
       mainPnl.add(ButtonPnl,BorderLayout.SOUTH);
       
       add(HeadingPnl,BorderLayout.NORTH);
       add(mainPnl);
       
       //pack();
       setVisible(true);
    }  
    private class Member{
        private String name;
        private String surname;
        private String Idno;
        private String Gender;
        private String contractType;
        private String personalTrainerNeeded;
        public static ArrayList<Member> membersList = new ArrayList<>();

        public Member() {
            
        }

        public Member(String name, String surname, String Idno, String Gender, String contractType, String personalTrainerNeeded) {
            this.name = name;
            this.surname = surname;
            this.Idno = Idno;
            this.Gender = Gender;
            this.contractType = contractType;
            this.personalTrainerNeeded = personalTrainerNeeded;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getSurname() {
            return surname;
        }

        public void setSurname(String surname) {
            this.surname = surname;
        }

        public String getIdno() {
            return Idno;
        }

        public void setIdno(String Idno) {
            this.Idno = Idno;
        }

        public String getGender() {
            return Gender;
        }

        public void setGender(String Gender) {
            this.Gender = Gender;
        }

        public String getContractType() {
            return contractType;
        }

        public void setContractType(String contractType) {
            this.contractType = contractType;
        }

        public String getPersonalTrainerNeeded() {
            return personalTrainerNeeded;
        }

        public void setPersonalTrainerNeeded(String personalTrainerNeeded) {
            this.personalTrainerNeeded = personalTrainerNeeded;
        }

        public ArrayList<Member> getMembersList() {
            return membersList;
        }

        public void setMembersList(ArrayList<Member> membersList) {
            this.membersList = membersList;
        }

        
        
        @Override
        public String toString() {
            return "===================================Member Details==================================\n"
                    + "Name:" + name + "\nSurname: " + surname + "\n Idno: " + Idno + "\nGender: " + Gender + "\nContractType: " + contractType + "\nPersonalTrainerNeeded: " + personalTrainerNeeded
                    +"\n========================================end====================================================\n";
        }
        
        
    }
    private class RegisterBttn implements ActionListener{

        @Override
        public void actionPerformed(ActionEvent e) {
            String Name = NameTxtFld.getText();
            String Surname = SurnameTxtFld.getText();
            String IdNo = IdNoTxtFld.getText();
            String Gender = (String) GenderComboBox.getSelectedItem();
            
            String TypeOfContract = "";
            
            if(Month_to_monthRadioBttn.isSelected()){
                TypeOfContract = "Month-to-month";
            }else if(SixMonthsRadioBttn.isSelected()){
                TypeOfContract = "Six Months";
            }else{
                TypeOfContract = "Annual";
            }
            String PersonalTrainerData = "";
            boolean PersonalTrainerNeeded = personalTrainerChckBox.isSelected();
            
            if(PersonalTrainerNeeded){
                PersonalTrainerData = "Yes";
            }else{
                PersonalTrainerData = "No";
            }
            Member member = new Member(Name,Surname,IdNo,Gender,TypeOfContract,PersonalTrainerData);
            
            String data = ""+member.toString();
            
            try {
                File theFile = new  File("C:\\Users\\lihle\\Downloads\\MembersDetails.txt");
                BufferedWriter bw = new BufferedWriter(new FileWriter(theFile,true));
                bw.write(data);
                bw.close();
            } catch (IOException ex){
                Logger.getLogger(MembershipForm.class.getName()).log(Level.SEVERE, null, ex);
            }

            JOptionPane.showMessageDialog(null,"Member successfully Registered","Member Registered",JOptionPane.INFORMATION_MESSAGE);
        }
        
    }//end Register Button anonymous Class
    private class SearchBttn implements ActionListener{

        @Override
        public void actionPerformed(ActionEvent e) {
            BufferedReader br;
            String line = "";
            String data = "";
            String Name = NameTxtFld.getText().trim();
            String Surname = SurnameTxtFld.getText();
            String IdNo = IdNoTxtFld.getText();
            String Gender = (String) GenderComboBox.getSelectedItem();
            boolean found = false;
            
            
            try {
                File theFile = new  File("C:\\Users\\lihle\\Downloads\\MembersDetails.txt");
                br = new BufferedReader(new FileReader(theFile));
                while((line = br.readLine())!=null){
                    if(line.toLowerCase().contains(Name.toLowerCase())){
                        data += "\n"+line;
                        found = true;
                        break;
                        
                    }
                }
                br.close();
                
                if(found){
                    CommentsTxtArea.setText("MATCH FOUND !!!\n"+data);
                 }else{
                    CommentsTxtArea.setText("MATCH NOT FOUND !!!\n"+data);
                }
                
                
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        } 
    }
    
    private class UpdateBttn implements ActionListener{

           @Override
           public void actionPerformed(ActionEvent e) {
             String Name = NameTxtFld.getText();
            String Surname = SurnameTxtFld.getText();
            String IdNo = IdNoTxtFld.getText();
            String Gender = (String) GenderComboBox.getSelectedItem();
            
            
            
            String TypeOfContract = "";
            
            if(Month_to_monthRadioBttn.isSelected()){
                TypeOfContract = "Month-to-month";
            }else if(SixMonthsRadioBttn.isSelected()){
                TypeOfContract = "Six Months";
            }else{
                TypeOfContract = "Annual";
            }
            String PersonalTrainerData = "";
            boolean PersonalTrainerNeeded = personalTrainerChckBox.isSelected();
            
            if(PersonalTrainerNeeded){
                PersonalTrainerData = "Yes";
            }else{
                PersonalTrainerData = "No";
            }
            
            Member member = new Member(Name,Surname,IdNo,Gender,TypeOfContract,PersonalTrainerData);
 
            boolean found = false;

          for (Member m : Member.membersList) {
            if (m.getIdno().equals(IdNo)) {
             m.setName(Name);
             m.setSurname(Surname);
              m.setGender(Gender);
             m.setContractType(TypeOfContract);
             m.setPersonalTrainerNeeded(PersonalTrainerData);
             found = true;
             break;
            }
          }
          
           if (!found) {
                Member newMember = new Member(Name, Surname, IdNo, Gender, TypeOfContract, PersonalTrainerData);
                Member.membersList.add(newMember);
            }
            
            
          String data = ""+member.toString();
            try {
                File theFile = new  File("C:\\Users\\lihle\\Downloads\\MembersDetails.txt");
                BufferedWriter bw = new BufferedWriter(new FileWriter(theFile,true));
                bw.write(data);
                bw.close();
            } catch (IOException ex){
                Logger.getLogger(MembershipForm.class.getName()).log(Level.SEVERE, null, ex);
            }

            JOptionPane.showMessageDialog(null,"Member successfully Updated","Member Updated",JOptionPane.INFORMATION_MESSAGE);
        
        }
           
    }
    private class RemoveBttn implements ActionListener {
    @Override
    public void actionPerformed(ActionEvent e) {
        String idToRemove = IdNoTxtFld.getText().trim();
        boolean removed = false;

        Iterator<Member> iterator = Member.membersList.iterator();
        while (iterator.hasNext()) {
            Member m = iterator.next();
            if (m.getIdno().equals(idToRemove)) {
                iterator.remove(); 
                removed = true;
                break;
            }
        }

        if (removed) {
            CommentsTxtArea.setText("Member with ID " + idToRemove + " has been removed.");
        } else {
            CommentsTxtArea.setText("No member found with ID: " + idToRemove);
        }
    }
    }
    
    private class DisplayAllBttn implements ActionListener{

           @Override
           public void actionPerformed(ActionEvent e) {
               String line = "";
               String data ="";
               
               BufferedReader  br;
               try {
                   File theFile = new  File("C:\\Users\\lihle\\Downloads\\MembersDetails.txt");
                   br = new BufferedReader(new FileReader(theFile));
                   
                   while((line = br.readLine())!=null){
                    
                        data += "\n"+line;
                    }
                     br.close();
                     CommentsTxtArea.setText(data);
               } catch (FileNotFoundException ex) {
                   Logger.getLogger(MembershipForm.class.getName()).log(Level.SEVERE, null, ex);
               } catch (IOException ex) {
                   Logger.getLogger(MembershipForm.class.getName()).log(Level.SEVERE, null, ex);
               }
                
           }
        
        }
    
     private class ClearFields implements ActionListener{

           @Override
           public void actionPerformed(ActionEvent e) {
               NameTxtFld.setText(" ");
              SurnameTxtFld.setText(" ");
             IdNoTxtFld.setText(" ");
             CommentsTxtArea.setText("Cleared ");
           }
        
    }
     private class ExitBttn implements ActionListener{

        @Override
        public void actionPerformed(ActionEvent e) {
           System.exit(0);
        }
         
     }
    
 }
