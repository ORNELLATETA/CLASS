public class BankAccount {

    private String customer_name;
    private String customer_email;
    private int customer_phonenumber;
    private int save_his_account_number;
    private double his_account_balance;
    private boolean is_account_active;
    private String account_type;

    //Constuetor
    public BankAccount(String customer_name,String customer_email,int customer_phonenumber,int save_his_account_number,double his_account_balance,boolean is_account_active,String account_type){
        this.customer_name=customer_name;
        this.customer_email=customer_email;
        this.customer_phonenumber=customer_phonenumber;
        this.save_his_account_number=save_his_account_number;
        this.his_account_balance=his_account_balance;
        this.is_account_active=is_account_active;
        this.account_type=account_type;

    }
    public BankAccount(){

    }
    @Override
    public String toString(){
return "customer_name="+customer_name+",customer_email="+customer_email+
        ",phone_number="+customer_phonenumber+",save_his_account_number="
        +save_his_account_number+",his_account_balance="+his_account_balance+",is_account_active="
        +is_account_active+",account_type="+account_type;
    }

}
