package com.mycompany.atm;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.time.LocalDate;

class Frame extends JFrame{
    Frame(String text){
        super(text);
        setSize(400, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setResizable(false);
        getContentPane().setBackground(new Color(0xE8F0F2));
        getContentPane().setBackground(Color.cyan);
        getRootPane().setBorder(BorderFactory.createLineBorder(Color.black, 5));
        ImageIcon icon = new ImageIcon("ATMLOGO.jpg");
        setIconImage(icon.getImage());
    } 
}
class Button extends JButton{
    Button(String text){
        super(text);
        setBackground(Color.darkGray);
        setForeground(Color.WHITE);
    }
}
class TextField extends JTextField{
    TextField(String text){
        super(text);
        setBackground(Color.blue);
        setForeground(Color.green);
    }
}
class Label extends JLabel{
    Label(String text){
        super(text);
        setHorizontalTextPosition(CENTER);
        super.setForeground(Color.blue);
    }
}
class ATMframes{
    public int amount(){
        Frame frame = new Frame("ATM simulator");
        frame.setSize(410,700);
        Label label = new Label("Select Amount");
        label.setBounds(5,25,400,60);
        label.setFont(new Font("Arial",Font.BOLD,30));
        label.setHorizontalAlignment(JLabel.CENTER);
        frame.add(label);
        Button b1 = new Button("500");
        Button b2 = new Button("1000");
        Button b3 = new Button("5000");
        Button b4 = new Button("10000");
        Button b5 = new Button("Custom");
        int x = 5, y = 100, w = 400, h = 100, g = 10;
        Button[] buttons = {b1, b2, b3, b4, b5};
        for(Button b : buttons){
            b.setBounds(x, y, w, h);
            b.setFont(new Font("Arial", Font.BOLD, 30));
            frame.add(b);
            y += h + g;
        }
        final int[] amt = {0};
        boolean[] pressed = {false};
        b1.addActionListener(e -> {
            amt[0] = 500;
            pressed[0] = true;
            frame.setVisible(false);
        });
        b2.addActionListener(e -> {
            amt[0] = 1000;
            pressed[0] = true;
            frame.setVisible(false);
        });
        b3.addActionListener(e -> {
            amt[0] = 5000;
            pressed[0] = true;
            frame.setVisible(false);
        });
        b4.addActionListener(e -> {
            amt[0] = 10000;
            pressed[0] = true;
            frame.setVisible(false);
        });
        b5.addActionListener(e -> {
            frame.setVisible(false);
            amt[0] = 0;
            pressed[0] = true;
        });
        
        frame.setVisible(true);
        while(!pressed[0]){
            try{
                Thread.sleep(100);
            } catch(InterruptedException ex){
                ex.printStackTrace();
            }
        }
        return amt[0];
    }
    public void success(){
        Frame frame = new Frame("Success");
        frame.setSize(400, 150);
        frame.setLayout(null);
        
        Label label = new Label("Transaction Successful");
        label.setFont(new Font("Arial", Font.BOLD, 24));
        label.setBounds(50, 50, 300, 50);

        frame.add(label);
        frame.setVisible(true);
    }

    public int customamount(){
        Frame frame = new Frame("aTN simulator");
    
        Label label = new Label("Enter Amount:");
        label.setBounds(70,30,230,20);
        label.setFont(new Font("Arial",Font.BOLD,30));
        label.setHorizontalAlignment(JLabel.CENTER);
        frame.add(label);
    
        TextField tf = new TextField("");
        tf.setBounds(50,60,300,30);
        tf.setFont(new Font("Arial",Font.BOLD,30));
        tf.setHorizontalAlignment(JTextField.CENTER);
        tf.setEditable(false);
        frame.add(tf);
    
        StringBuilder amount = new StringBuilder();  
        final String[] stramt = {""};
    
        int x = 5, y = 120, width = 120, height = 75, gap = 6;
        for(int digit = 1;digit < 10; digit ++){
            Button button = new Button(String.valueOf(digit));
            button.setFont(new Font("Arial", Font.BOLD, 35));
            button.setBounds(x,y,width,height);
            button.addActionListener(e -> {
                amount.append(button.getText());
                stramt[0] = amount.toString();
                tf.setText(stramt[0]);  
            });
            x += width + gap;
            if (digit % 3 == 0) {
                y += height + gap;
                x = 5;
            }
            frame.add(button);
        }
    
        y = 363;
        x = 5;
        Button backspace = new Button("Del");
        backspace.setBounds(x,y,width,height);
        backspace.setFont(new Font("Arial", Font.BOLD, 35));
        backspace.addActionListener(e -> {
            if (amount.length() > 0) {
                amount.deleteCharAt(amount.length() - 1);
                stramt[0] = amount.toString();
                tf.setText(stramt[0]);
            }
        });
        frame.add(backspace);
        
        x += width + gap;
        Button btn0 = new Button("0");
        btn0.setBounds(x,y,width,height);
        btn0.setFont(new Font("Arial", Font.BOLD, 35));
        btn0.addActionListener(e -> {
            amount.append("0");
            stramt[0] = amount.toString();
            tf.setText(stramt[0]);
        });
        frame.add(btn0);
        
        x += width + gap;
        Button clear = new Button("Clear");
        clear.setBounds(x,y,width,height);
        clear.setFont(new Font("Arial", Font.BOLD, 26));
        clear.addActionListener(e -> {
            amount.setLength(0);
            stramt[0] = ""; 
            tf.setText("");
        });
        frame.add(clear);
        x = 5;
        y += height + gap;
        Button Enter = new Button("Enter");
        Enter.setBounds(x,y,width*3+gap*2,height);
        Enter.setFont(new Font("Arial", Font.BOLD, 26));
        
        final boolean[] ent=  {false};
        Enter.addActionListener(e -> {
            if (stramt[0].length() != 0) {
                ent[0]=true;
                frame.setVisible(false);
            }
        });
        frame.add(Enter);
        
        frame.setVisible(true);
        while(!ent[0]){
            try{
                Thread.sleep(100);
            } catch(InterruptedException ex){
                ex.printStackTrace();
            }
        }
        frame.setVisible(false);
        return Integer.parseInt(stramt[0]);
    }
    public int key(){
        Frame frame = new Frame("ATM simulator");
        
        Label label = new Label("Enter primary key:");
        label.setBounds(30,25,310,20);
        label.setFont(new Font("Arial",Font.BOLD,30));
        label.setHorizontalAlignment(JLabel.CENTER);
        frame.add(label);
        
        TextField tf= new TextField("");
        tf.setBounds(50,65,300,30);
        tf.setFont(new Font("Arial",Font.BOLD,30));
        tf.setHorizontalAlignment(JTextField.CENTER);
        tf.setEditable(false);
        frame.add(tf);
        
        StringBuilder pin = new StringBuilder();  
        final String[] strpin = {""};
        
        int x = 5, y = 120, width = 120, height = 75, gap = 6;
        for(int digit = 1;digit < 10; digit ++){
            Button button = new Button(String.valueOf(digit));
            button.setFont(new Font("Arial", Font.BOLD, 35));  // Increase font size
            
            button.setBounds(x,y,width,height);
            
            button.addActionListener(e -> {
                pin.append(button.getText());
                strpin[0] = pin.toString();
                tf.setText(strpin[0]);  
            });

            x += width + gap;
            
            if (digit % 3 == 0) {  
                y += height + gap;
                x = 5;  
            }
            frame.add(button);
        }
        y = 363;
        x = 5;
        Button backspace = new Button("Del");
        backspace.setBounds(x,y,width,height);
        backspace.setFont(new Font("Arial", Font.BOLD, 35));
        backspace.addActionListener(e -> {
            if (pin.length() > 0) {
                pin.deleteCharAt(pin.length() - 1);
                strpin[0] = pin.toString();
                tf.setText(strpin[0]);
            }
        });
        
        frame.add(backspace);
        
        x += width + gap;
        
        Button btn0 = new Button("0");
        btn0.setBounds(x,y,width,height);
        btn0.setFont(new Font("Arial", Font.BOLD, 35));
        btn0.addActionListener(e -> {
            pin.append("0");
            strpin[0] = pin.toString();
            tf.setText(strpin[0]);
        });
        frame.add(btn0);
        
        x += width + gap;
        
        Button clear = new Button("Clear");
        clear.setBounds(x,y,width,height);
        clear.setFont(new Font("Arial", Font.BOLD, 26));
        clear.addActionListener(e -> {
            pin.setLength(0);
            strpin[0] = ""; 
            tf.setText("");
        });

        frame.add(clear);
        x=5;
        y += height + gap;
        Button Enter = new Button("Enter");
        Enter.setBounds(x,y,width*3+gap*2,height);
        Enter.setFont(new Font("Arial", Font.BOLD, 26));
        
        final boolean[] ent=  {false};
        Enter.addActionListener(e -> {
            if (strpin[0].length() != 0) {
                ent[0]=true;
                frame.setVisible(false);
            }
        });
        frame.add(Enter);
        
        frame.setVisible(true);
        while(!ent[0]){
            try{
                Thread.sleep(100);
            }catch(InterruptedException ex){
                ex.printStackTrace();
            }
        }
        frame.setVisible(false);
        int ret = Integer.parseInt(strpin[0]);
        return ret;
    }
    public int pin(){
        Frame frame = new Frame("ATM simulator");
        
        Label label = new Label("Enter PIN:");
        label.setBounds(70,30,230,20);
        label.setFont(new Font("Arial",Font.BOLD,30));
        label.setHorizontalAlignment(JLabel.CENTER);
        frame.add(label);
        
        TextField tf= new TextField("");
        tf.setBounds(50,60,300,30);
        tf.setFont(new Font("Arial",Font.BOLD,30));
        tf.setHorizontalAlignment(JTextField.CENTER);
        tf.setEditable(false);
        frame.add(tf);
        
        StringBuilder pin = new StringBuilder();  
        final String[] strpin = {""};
        
        int x = 5, y = 120, width = 120, height = 75, gap = 6;
        for(int digit = 1;digit < 10; digit ++){
            Button button = new Button(String.valueOf(digit));
            button.setFont(new Font("Arial", Font.BOLD, 35));  // Increase font size
            
            button.setBounds(x,y,width,height);
            
            button.addActionListener(e -> {
                pin.append(button.getText());
                strpin[0] = pin.toString();
                tf.setText("x".repeat(pin.length()));  
            });
            x += width + gap;
            
            if (digit % 3 == 0) {  
                y += height + gap;
                x = 5;  
            }
            frame.add(button);
        }
        y = 363;
        x = 5;
        Button backspace = new Button("Del");
        backspace.setBounds(x,y,width,height);
        backspace.setFont(new Font("Arial", Font.BOLD, 35));
        backspace.addActionListener(e -> {
            if (pin.length() > 0) {
                pin.deleteCharAt(pin.length() - 1);
                strpin[0] = pin.toString();
                tf.setText("x".repeat(pin.length()));
            }
        });
        
        frame.add(backspace);
        
        x += width + gap;
        
        Button btn0 = new Button("0");
        btn0.setBounds(x,y,width,height);
        btn0.setFont(new Font("Arial", Font.BOLD, 35));
        btn0.addActionListener(e -> {
            pin.append("0");
            strpin[0] = pin.toString();
            tf.setText("x".repeat(pin.length()));
        });
        frame.add(btn0);
        
        x += width + gap;
        
        Button clear = new Button("Clear");
        clear.setBounds(x,y,width,height);
        clear.setFont(new Font("Arial", Font.BOLD, 26));
        clear.addActionListener(e -> {
            pin.setLength(0);
            strpin[0] = ""; 
            tf.setText("");
        });

        frame.add(clear);
        x=5;
        y += height + gap;
        Button Enter = new Button("Enter");
        Enter.setBounds(x,y,width*3+gap*2,height);
        Enter.setFont(new Font("Arial", Font.BOLD, 26));
        
        final boolean[] ent=  {false};
        Enter.addActionListener(e -> {
            if (strpin[0].length() != 0) {
                ent[0]=true;
                frame.setVisible(false);
            }
        });
        frame.add(Enter);
        
        frame.setVisible(true);
        while(!ent[0]){
            try{
                Thread.sleep(100);
            }catch(InterruptedException ex){
                ex.printStackTrace();
            }
        }
        int n = Integer.parseInt(strpin[0]);
        return n;
    }
    public static char accounttype(){
        Frame frame =new Frame("ATM simulator");
        frame.setSize(410,700);
        
        Label label = new Label("Coose a card to insert");
        label.setBounds(5,30,400,60);
        label.setFont(new Font("Arial",Font.BOLD,30));
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setFont(new Font("Arial",Font.BOLD,30));
        frame.add(label);
        
        Button btn1 = new Button("Default");
        btn1.setFont(new Font("Arial",Font.BOLD,30));
        btn1.setBounds(5,90,400,170);
        frame.add(btn1);
        Button btn2 = new Button("Current");
        btn2.setFont(new Font("Arial",Font.BOLD,30));
        btn2.setBounds(5,260,400,170);
        frame.add(btn2);
        Button btn3 = new Button("Savings");
        btn3.setFont(new Font("Arial",Font.BOLD,30));
        btn3.setBounds(5,430,400,170);
        frame.add(btn3);
        
        char[] str = {' '};
        boolean[] buttonpressed = {false};
        
        btn1.addActionListener(e ->{
            str[0] = 'd';
            buttonpressed[0] = true;
            frame.setVisible(false);
        });
        
        btn2.addActionListener(e ->{
            str[0] = 'c';
            buttonpressed[0] = true;
            frame.setVisible(false);
        });
        
        btn3.addActionListener(e ->{
            str[0] = 's';
            buttonpressed[0] = true;
            frame.setVisible(false);
        });
        
        frame.setVisible(true);
        while(!buttonpressed[0]){
            try{
                Thread.sleep(100);
            }catch(InterruptedException ex){
                ex.printStackTrace();
            }
        }
        return str[0];
    }
    public char transaction(){
        Frame frame =new Frame("ATM simulator");
        frame.setSize(410,700);
        Label label = new Label("Choose a transaction");
        label.setBounds(5,30,400,60);
        label.setFont(new Font("Arial",Font.BOLD,20));
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setFont(new Font("Arial",Font.BOLD,30));
        frame.add(label);
        
        Button btn1 = new Button("Deposit");
        btn1.setFont(new Font("Arial",Font.BOLD,30));
        btn1.setBounds(5,90,400,100);
        frame.add(btn1);
        Button btn2 = new Button("Withdraw");
        btn2.setFont(new Font("Arial",Font.BOLD,30));
        btn2.setBounds(5,190,400,100);
        frame.add(btn2);
        Button btn3 = new Button("Fast Cash");
        btn3.setFont(new Font("Arial",Font.BOLD,30));
        btn3.setBounds(5,290,400,100);
        frame.add(btn3);
        Button btn4 = new Button("Balance inquiry");
        btn4.setFont(new Font("Arial",Font.BOLD,30));
        btn4.setBounds(5,390,400,100);
        frame.add(btn4);
        Button btn5 = new Button("Mini Slip");
        btn5.setFont(new Font("Arial",Font.BOLD,30));
        btn5.setBounds(5,490,400,100);
        frame.add(btn5);
        
        char[] str = {' '};
        boolean[] buttonpressed = {false};
        
        btn1.addActionListener(e ->{
            str[0] = 'd';
            buttonpressed[0] = true;
            frame.setVisible(false);
        });
        
        btn2.addActionListener(e ->{
            str[0] = 'w';
            buttonpressed[0] = true;
            frame.setVisible(false);
        });
        
        btn3.addActionListener(e ->{
            str[0] = 'f';
            buttonpressed[0] = true;
            frame.setVisible(false);
        });
        btn4.addActionListener(e ->{
            str[0] = 'b';
            buttonpressed[0] = true;
            frame.setVisible(false);
        });
        btn5.addActionListener(e ->{
            str[0] = 'm';
            buttonpressed[0] = true;
            frame.setVisible(false);
        });
        
        frame.setVisible(true);
        while(!buttonpressed[0]){
            try{
                Thread.sleep(100);
            }catch(InterruptedException ex){
                ex.printStackTrace();
            }
        }
        return str[0];
    }
    public int fastCashAmount() {
        Frame frame = new Frame("ATM - Fast Cash");
        frame.setSize(410, 700);
        frame.setLayout(null);

        Label label = new Label("Select an amount");
        label.setBounds(5, 30, 400, 60);
        label.setFont(new Font("Arial", Font.BOLD, 30));
        label.setHorizontalAlignment(JLabel.CENTER);
        frame.add(label);

        String[] options = {"500", "1000", "2000", "5000", "10000"};
        int[] amounts = {500, 1000, 2000, 5000, 10000};
        final int[] selectedAmount = {-1};
        final boolean[] pressed = {false};

        int y = 100;
        for (int i = 0; i < options.length; i++) {
            Button btn = new Button(options[i]);
            btn.setFont(new Font("Arial", Font.BOLD, 30));
            btn.setBounds(5, y, 400, 100);

            int amt = amounts[i];

            btn.addActionListener(e -> {
                selectedAmount[0] = amt;
                
                pressed[0] = true;
                frame.setVisible(false);
            });

            frame.add(btn);
            y += 110;
        }
        
        frame.setVisible(true);
        
        while (!pressed[0]) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
        }
        return selectedAmount[0];
    }
    public void wrongpinerror(){
        Frame frame = new Frame("ATM frames");
        frame.setSize(750, 150);
        
        Label l = new Label("Your card is now stuck Please contact your bank to get more information");
        l.setBounds(5,30,730,60);
        l.setFont(new Font("Arial",Font.BOLD,18));
        l.setHorizontalAlignment(JLabel.CENTER);
        frame.add(l);
        frame.setVisible(true);
    }
    public void wrongkeyerror(){
        Frame frame = new Frame("ATM frames");
        frame.setSize(450, 150);
        
        Label l = new Label("Account doesn't exist");
        l.setBounds(5,30,440,60);
        l.setFont(new Font("Arial",Font.BOLD,18));
        l.setHorizontalAlignment(JLabel.CENTER);
        frame.add(l);
        frame.setVisible(true);
    }
    public boolean slip(){
        Frame frame = new Frame("ATM Simulator");
        frame.setSize(300,300);
        
        Label l = new Label("Do tou want to print a slip");
        l.setBounds(15,30,270,30);
        l.setFont(new Font("Arial",Font.BOLD,18));
        l.setHorizontalAlignment(JLabel.CENTER);
        frame.add(l);
        
        Button btn1 = new Button("yes");
        Button btn2 = new Button("no");
        int x = 5, y = 60, w = 290, h = 60,g=5;
        btn1.setBounds(x,y,w,h);
        y = y + h + g;
        btn2.setBounds(x, y, w,h);
        btn1.setFont(new Font("Arial",Font.BOLD,18));
        btn2.setFont(new Font("Arial",Font.BOLD,18));
        boolean press[]= {false,false};
        
        btn1.addActionListener(e ->{
            press[0]=true;
            press[1]=true;
        });
        btn2.addActionListener(e ->{
            press[0]=true;
        });
        frame.add(btn1);
        frame.add(btn2);
        
        frame.setVisible(true);
        while(!press[0]){
            try{
                Thread.sleep(100);
            }catch(InterruptedException ex){
                ex.printStackTrace();
            }
        }
        frame.setVisible(false);
        return press[1];
    }
}
class Card {
    Account account;
    Bank bank;
    private int pin;
    String primary_key;
    
    Card(int primaryKey) {
        try {
            String dbURL = "jdbc:ucanaccess://testdb.accdb";
            Connection conn = DriverManager.getConnection(dbURL);
            
            String sql = "SELECT Acc_num, Acc_type, Acc_balance, Bank_name, Bank_number, Bank_branch, pin FROM Accounts WHERE key = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, String.valueOf(primaryKey));

            ResultSet rs = pst.executeQuery();
            
            if (rs.next()) {
                String accNum = rs.getString("Acc_num");
                String accType = rs.getString("Acc_type");
                double accBalance = rs.getDouble("Acc_balance");

                String bankName = rs.getString("Bank_name");
                String bankNumber = rs.getString("Bank_number");
                String bankBranch = rs.getString("Bank_branch");

                this.pin = Integer.parseInt(rs.getString("pin"));
                this.primary_key = String.valueOf(primaryKey);

                this.account = new Account(accNum, accType, accBalance);
                this.bank = new Bank(bankName, bankNumber, bankBranch);
            } else {
                ATMframes f = new ATMframes();
                f.wrongkeyerror();
            }
            
            rs.close();
            pst.close();
            conn.close();
            
        } catch (Exception e) {
            System.out.println("Error retrieving card data: " + e.getMessage());
            System.exit(0);
        }
    }
    public boolean verifypin(int pin){
        if(pin==this.pin){
            return true;
        }
        else{
            return false;
        }
    }
}
class Account {
    private String acc_num;
    private String acc_type;
    private double acc_balance;
    
    Account(String acc_num, String acc_type, double acc_balance) {
        this.acc_num = acc_num;
        this.acc_type = acc_type;
        this.acc_balance = acc_balance;
    }
    public void setbalance(double balance){this.acc_balance=balance;}
    
    public double getbalance(){return this.acc_balance;}
    public String getnum(){return this.acc_num;}
}
class Bank {
    private String bank_name;
    private String bank_number;
    private String bank_branch;
    
    Bank(String bank_name, String bank_number, String bank_branch) {
        this.bank_name = bank_name;
        this.bank_number = bank_number;
        this.bank_branch = bank_branch;
    }
    public String[] details(){
        String[] details = {this.bank_name,this.bank_branch,this.bank_number};
        return details;
    }
}
abstract class Transaction{
    Card card;
    double anouunt;
    public void saveTransaction(int key, double balance) {
        try {
            LocalDate currentDate = LocalDate.now();
            String formattedDate = currentDate.toString(); // "yyyy-MM-dd"

            String dbURL = "jdbc:ucanaccess://testdb.accdb";
            try (Connection conn = DriverManager.getConnection(dbURL)) {
                String sql = "INSERT INTO [Transaction] ([key], [Date], [change]) VALUES (?, ?, ?)";
                try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                    pstmt.setString(1, String.valueOf(key)); // or use setInt if [key] is Number
                    pstmt.setString(2, formattedDate);       // or setDate if [Date] is Date/Time
                    pstmt.setDouble(3, balance);
                
                    pstmt.executeUpdate();
                    System.out.println("Transaction saved successfully.");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error saving transaction: " + e.getMessage());
        }
        
    }
    abstract void slip(Card card,String transaction);
    public Frame sliplayout(Card card){
        Frame f = new Frame("Transaction Slip");;
        f.setSize(400,400);
        f.setLayout(null);
        f.getContentPane().setBackground(Color.WHITE);
        
        String[] details = card.bank.details(); // [name, branch, number]
        
        java.time.LocalDateTime now = java.time.LocalDateTime.now();
        String date = now.toLocalDate().toString();
        String time = now.toLocalTime().withNano(0).toString(); // hh:mm:ss
        
        JLabel bankName = new JLabel(details[0]);
        JLabel bankBranch = new JLabel(details[1]);
        JLabel bankNumber = new JLabel(details[2]);
        
        JLabel dateLabel = new JLabel("Date: " + date);
        JLabel timeLabel = new JLabel("Time: " + time);
        
        bankName.setBounds(50, 20, 200, 20);
        bankBranch.setBounds(50, 45, 200, 20);
        bankNumber.setBounds(50, 70, 200, 20);
        dateLabel.setBounds(50, 110, 150, 20);
        timeLabel.setBounds(220, 110, 150, 20);
        
        f.add(bankName);
        f.add(bankBranch);
        f.add(bankNumber);
        f.add(dateLabel);
        f.add(timeLabel);
        
        return f;
    }
}
class Withdraw extends Transaction{
    double oldbalance;
    double newbalance;
    private double difference;
    
    Withdraw(Card card, int difference){
        this.card = card;
        this.difference = difference;
    }
    public void transaction(){
        this.oldbalance = card.account.getbalance();
        this.newbalance = this.oldbalance + this.difference;
        card.account.setbalance(this.newbalance);
        this.updateBalance(Integer.parseInt(card.primary_key));
        super.saveTransaction(Integer.parseInt(card.primary_key),this.difference);
    }
    @Override
    public void slip(Card card, String transaction){
        double amount = this.difference;
        Frame frame = sliplayout(card);
        frame.setLayout(null);
        
        JLabel transactionLabel = new JLabel(transaction);
        JLabel balanceLabel = new JLabel("Balance: ");
        JLabel balanceValue = new JLabel("₨ " + card.account.getbalance());
        JLabel changeLabel = new JLabel("Change:");
        JLabel changeValue = new JLabel("₨ " + amount);

        transactionLabel.setBounds(150, 160, 200, 20);
        balanceLabel.setBounds(50, 190, 100, 20);
        balanceValue.setBounds(250, 190, 100, 20);
        changeLabel.setBounds(50, 210, 100, 20);
        changeValue.setBounds(250, 210, 100, 20);

        JLabel success = new JLabel("Transaction has been successful");
        JLabel warn1 = new JLabel("please never share this receipt");
        JLabel warn2 = new JLabel("with anyone");

        success.setBounds(80, 240, 250, 20);
        warn1.setBounds(90, 260, 250, 20);
        warn2.setBounds(140, 280, 150, 20);

        frame.add(transactionLabel);
        frame.add(balanceLabel);
        frame.add(balanceValue);
        frame.add(changeLabel);
        frame.add(changeValue);
        frame.add(success);
        frame.add(warn1);
        frame.add(warn2);
        
        frame.setVisible(true);
    }
    public void updateBalance(int key) {
        String url = "jdbc:ucanaccess://testdb.accdb";
        
        String sql = "UPDATE Accounts SET Acc_balance = ? WHERE key = ?";
        
        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setDouble(1, this.newbalance);
            pstmt.setInt(2, key);
            
            int affectedRows = pstmt.executeUpdate();
            System.out.println("Bakance updated");            
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
class Deposit extends Transaction{
    private double oldbalance;
    private double newbalance;
    private double difference;
    
    Deposit(Card card, int difference){
        this.card = card;
        this.difference = difference;
    }
    public void transaction(){
        this.oldbalance = card.account.getbalance();
        this.newbalance = this.oldbalance + this.difference;
        card.account.setbalance(this.newbalance);
        this.updateBalance(Integer.parseInt(card.primary_key));
        super.saveTransaction(Integer.parseInt(card.primary_key),this.difference);
    }
    @Override
    public void slip(Card card, String transaction){
        Frame frame = sliplayout(card);
        frame.setLayout(null);
        double amount = this.difference;
        
        JLabel transactionLabel = new JLabel(transaction);
        JLabel balanceLabel = new JLabel("Balance: ");
        JLabel balanceValue = new JLabel("₨ " + card.account.getbalance());
        JLabel changeLabel = new JLabel("Change:");
        JLabel changeValue = new JLabel("₨ " + amount);
        
        transactionLabel.setBounds(150, 160, 200, 20);
        balanceLabel.setBounds(50, 190, 100, 20);
        balanceValue.setBounds(250, 190, 100, 20);
        changeLabel.setBounds(50, 210, 100, 20);
        changeValue.setBounds(250, 210, 100, 20);

        JLabel success = new JLabel("Transaction has been successful");
        JLabel warn1 = new JLabel("please never share this receipt");
        JLabel warn2 = new JLabel("with anyone");

        success.setBounds(80, 240, 250, 20);
        warn1.setBounds(90, 260, 250, 20);
        warn2.setBounds(140, 280, 150, 20);

        frame.add(transactionLabel);
        frame.add(balanceLabel);
        frame.add(balanceValue);
        frame.add(changeLabel);
        frame.add(changeValue);
        frame.add(success);
        frame.add(warn1);
        frame.add(warn2);
        
        frame.setVisible(true);
    }    
    public void updateBalance(int key) {
        String url = "jdbc:ucanaccess://testdb.accdb";
        
        String sql = "UPDATE Accounts SET Acc_balance = ? WHERE key = ?";
        
        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setDouble(1, this.newbalance);
            pstmt.setInt(2, key);
            
            int affectedRows = pstmt.executeUpdate();
            
            System.out.println("Bakance updated");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
class FastCash extends Transaction{
    double oldbalance;
    double newbalance;
    private double difference;
    
    FastCash(Card card, int difference){
        this.card = card;
        this.difference = difference;
    }
    public void transaction(){
        this.oldbalance = card.account.getbalance();
        this.newbalance = this.oldbalance + this.difference;
        card.account.setbalance(this.difference);
        this.updateBalance(Integer.parseInt(card.primary_key));
        super.saveTransaction(Integer.parseInt(card.primary_key),this.difference);
    }
    @Override
    public void slip(Card card, String transaction){
        Frame frame = sliplayout(card);
        double amount = this.difference;
        frame.setLayout(null);
        
        JLabel transactionLabel = new JLabel(transaction);
        JLabel balanceLabel = new JLabel("Balance: ");
        JLabel balanceValue = new JLabel("₨ " + card.account.getbalance());
        JLabel changeLabel = new JLabel("Change:");
        JLabel changeValue = new JLabel("₨ " + amount);

        transactionLabel.setBounds(150, 160, 200, 20);
        balanceLabel.setBounds(50, 190, 100, 20);
        balanceValue.setBounds(250, 190, 100, 20);
        changeLabel.setBounds(50, 210, 100, 20);
        changeValue.setBounds(250, 210, 100, 20);

        JLabel success = new JLabel("Transaction has been successful");
        JLabel warn1 = new JLabel("please never share this receipt");
        JLabel warn2 = new JLabel("with anyone");

        success.setBounds(80, 240, 250, 20);
        warn1.setBounds(90, 260, 250, 20);
        warn2.setBounds(140, 280, 150, 20);

        frame.add(transactionLabel);
        frame.add(balanceLabel);
        frame.add(balanceValue);
        frame.add(changeLabel);
        frame.add(changeValue);
        frame.add(success);
        frame.add(warn1);
        frame.add(warn2);
        
        frame.setVisible(true);
    }
    public void updateBalance(int key) {
        String url = "jdbc:ucanaccess://testdb.accdb";
        
        String sql = "UPDATE Accounts SET Acc_balance = ? WHERE key = ?";
        
        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setDouble(1, this.newbalance);
            pstmt.setInt(2, key);
            
            int affectedRows = pstmt.executeUpdate();
            System.out.println("Bakance updated");
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
class BalanceInquiry extends Transaction{
    @Override
    public void slip(Card card, String transaction){
        JFrame frame = sliplayout(card);
        frame.setLayout(null);
        
        JLabel title = new JLabel(transaction);
        title.setBounds(135, 150, 200, 20);
        frame.add(title);
        
        double balanceAmount = card.account.getbalance();
        JLabel balance = new JLabel("Balance: " + balanceAmount);
        balance.setBounds(135, 180, 200, 20);
        frame.add(balance);
        
        String[] messages = {
            "Please do not share this slip with anyone.",
            "Keep this receipt safe and private.",
            "Avoid disclosing this transaction slip.",
            "This slip is confidential. Handle with care.",
            "Secure your slip. Don't share it publicly."
        };
        String footerMessage = messages[new java.util.Random().nextInt(messages.length)];
        JLabel footer = new JLabel(footerMessage);
        footer.setBounds(60, 240, 300, 20);
        frame.add(footer);

        frame.setVisible(true);
    }
}
class MiniSlip extends Transaction{
    public String[] getLast5Transactions(String key) {
        String[] results = new String[5];
        
        try {
            String dbURL = "jdbc:ucanaccess://Testdb.accdb";
            Connection conn = DriverManager.getConnection(dbURL);
            
            String sql = "SELECT TOP 5 [Date], [Change] FROM Transaction WHERE [key] = ? ORDER BY [Date] DESC";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, key);
            ResultSet rs = pstmt.executeQuery();
            
            int index = 0;
            while (rs.next() && index < 5) {
                String dateStr = rs.getString("Date");
                double change = rs.getDouble("Change");
                
                String formatted = String.format("%s%30s", dateStr, change);
                results[index] = formatted;
                index++;
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println(e.getMessage());
        }
        
        return results;
    }
    @Override
    public void slip(Card card, String transaction){
        JFrame frame = sliplayout(card);
        frame.setLayout(null);

        JLabel title = new JLabel("Mini Slip");
        title.setBounds(160, 150, 200, 20);
        frame.add(title);

        JLabel dateHead = new JLabel("Date:");
        JLabel changeHead = new JLabel("Change in Balance:");
        dateHead.setBounds(50, 175, 150, 20);
        changeHead.setBounds(200, 175, 150, 20);
        frame.add(dateHead);
        frame.add(changeHead);

        String[] list = this.getLast5Transactions(String.valueOf(card.primary_key)); 

        int y = 200;
        for(String h : list){
            JLabel d = new JLabel(h);
            d.setBounds(50, y, 200, 20);
            frame.add(d);
            y += 20;
        }
        frame.setVisible(true);
    }
    
}

public class Atm{
    public static void main(String[] args){
        ATMframes f = new ATMframes();
        int key = f.key();
        Card card = new Card(key);
        boolean b = false;
        for(int i = 0; i < 3 && !b; i++){
            b = card.verifypin(f.pin());
        }
        if(!b){f.wrongpinerror();}
        else{
            f.accounttype();
            char transaction = f.transaction();
            int n;
            switch(transaction){
                case 'w':
                    n = f.amount();
                    if(n == 0){ n = f.customamount();}
                    n = 0 - n;
                    Withdraw withdraw = new Withdraw(card,n);
                    while(n > card.account.getbalance()){n=f.amount();}
                    withdraw.transaction();
                    if(f.slip()){withdraw.slip(card,"Withdraw");}
                    else{f.success();}
                    break;
                case 'd':
                    n = f.amount();
                    if(n == 0){ n = f.customamount();}
                    Deposit deposit = new Deposit(card,n);
                    deposit.transaction();
                    if(f.slip()){deposit.slip(card,"Deposit");}
                    else{f.success();}
                    break;
                case 'f':
                    n = f.fastCashAmount();
                    FastCash fastcash = new FastCash(card,n);
                    fastcash.transaction();
                    if(f.slip()){fastcash.slip(card,"Fast Cash");}
                    else{f.success();}
                    break;
                case 'b':
                    BalanceInquiry bs = new BalanceInquiry();
                    bs.slip(card, "Balance Inquiry");
                    break;
                case 'm':
                    MiniSlip ms = new MiniSlip();
                    ms.slip(card,"Mini Slip");
                    break;
            }
        }
    }
}