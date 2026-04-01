package advancedstudentsystem;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Random;

public class AdvancedSystem {
    public static void main(String[] args) {
        ArrayList<User> list = new ArrayList<>();
        while (true) {
            System.out.println("欢迎来到升级版学生管理系统");
            System.out.println("请选择操作 1登录 2注册 3忘记密码");
            Scanner sc = new Scanner(System.in);

            String choice = sc.next();
            switch(choice){
                case "1" -> loginUser(list);
                case "2" -> registerUser(list);
                case "3" -> forgetPassword(list);
                default -> System.out.println("输入错误，请重新输入");
            }
        }
    }

//用户注册的方法
    public static void registerUser(ArrayList<User> list) {
        System.out.println("用户注册");
        while (true) {
            Scanner sc = new Scanner(System.in);
            System.out.println("请输入用户名：");
            String userName = sc.next();
            if(!isRuleUsername(userName)){
                System.out.println("用户名格式错误，请重新输入");
            }
            else if(isExistUsername(list,userName)) {
                System.out.println("该用户名已存在，不能重复注册");
            }
            else {
                System.out.println("用户名注册格式正确");
                while (true) {
                    System.out.println("请输入密码：");
                    String password1 = sc.next();
                    System.out.println("请再次输入密码：");
                    String password2 = sc.next();
                    if (password1.equals(password2)) {
                        System.out.println("密码格式正确");
                        while(true){
                            System.out.println("请输入身份证号：");
                            String idNumber = sc.next();
                            if(isRuleIdNumber(idNumber)){
                                System.out.println("身份证号格式正确");

                                while (true) {
                                    System.out.println("请输入手机号：");
                                    String phoneNumber = sc.next();
                                    if (isRulePhoneNumber(phoneNumber)){
                                        System.out.println("手机号格式正确");
//                                        将用户名、密码、身份证号、手机号添加到用户列表中
                                        User u = new User(userName, password1, idNumber, phoneNumber);
                                        list.add(u);
                                        System.out.println("注册成功");
                                        break;
                                    }
                                    else{
                                        System.out.println("手机号格式错误，请重新输入");
                                    }
                                }

                                break;
                            }
                            else {
                                System.out.println("身份证号格式错误，请重新输入");
                            }
                        }
                        break;
                    }
                    else {
                        System.out.println("两次密码输入不一致，请重新输入");
                    }
                }
                break;
            }
        }
    }

//    判断用户名是否存在的方法
    public static boolean isExistUsername(ArrayList<User> list,String name) {
        for (int i = 0; i < list.size(); i++) {
            if(list.get(i).getUserName().equals(name))
                return true;
        }
        return false;
    }
//    用户名是否合规的方法
    public static boolean isRuleUsername(String name) {
        int sum = 0;
        int count = 0;
        for (int i = 0; i < name.length(); i++) {
        char c = name.charAt(i);
        if(c >= '0' && c <= '9')
            sum ++;
        if(c >= 'a' && c <= 'z' || c >= 'A' && c <= 'Z')
            count ++;
        }
        if(name.length() >= 3 && name.length() <= 15){
            if(sum > 0 && count > 0)
                return true;
        }
        return false;

    }
//    判断身份证号是否合规的方法
    public static boolean isRuleIdNumber(String idNumber) {
        if(idNumber.length() != 18)
            return false;
        char c = idNumber.charAt(0);
        if(c =='0')
            return false;
        int sum = 0;
        for (int i = 0; i < idNumber.length() - 1; i++) {
            char d = idNumber.charAt(i);
            if(d >= '0' && d <= '9')
                sum ++;
        }
        if(sum != 17)
            return false;
        char e = idNumber.charAt(17);
        if(!(e >= '0' && e <= '9' || e == 'X' || e == 'x'))
            return false;
        return true;
    }
//    判断手机号是否合规的方法
    public static boolean isRulePhoneNumber(String phoneNumber) {
        if(phoneNumber.length() != 11)
            return false;
        char c = phoneNumber.charAt(0);
        if(c == '0')
            return false;
        int sum = 0;
        for (int i = 0; i < phoneNumber.length(); i++) {
            char d = phoneNumber.charAt(i);
            if(d >= '0' && d <= '9')
                sum ++;
        }
        if(sum != 11)
            return false;
        return true;
    }
//    用户登录的方法
    public static void loginUser(ArrayList<User> list) {
        for (int i = 0; i < 3; i++) {
            System.out.println("用户登录");
            Scanner sc = new Scanner(System.in);
            System.out.println("请输入用户名：");
            String userName = sc.next();
            if (isExistUsername(list, userName)) {
                System.out.println("用户名存在");
                System.out.println("请输入密码：");
                String password = sc.next();
                //生成验证码
                String code = generateCode();
                System.out.println("验证码为：" + code);
                System.out.println("请输入验证码：");
                String inputCode = sc.next();
                if (code.equals(inputCode)) {
                    String password1 = queryPassword(list, userName);
                    if(password1.equals(password)){
                        System.out.println("登录成功");
                        break;
                    }
                    else{
                        System.out.println("密码错误，请重新输入");
                    }
                } else {
                    System.out.println("验证码错误，请重新输入");
                }

            }
            else {
                System.out.println("用户名未注册，请先注册");
                return;
            }
        }

    }
//    生成验证码的方法
    public static String generateCode() {
        String[] s = {"A","B","C","D","E","F","G","H","I","J","K",
                "L","M","N","O","P","Q","R","S","T","U","V","W","X","Y","Z",
                "a","b","c","d","e","f","g","h","i","j","k","l","m","n","o",
                "p","q","r","s","t","u","v","w","x","y","z"};
        Random r = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 5; i++) {
            int index = r.nextInt(s.length);
            String temp = s[index];
            sb.append(temp);
        }
        int num = r.nextInt(10);
        sb.append(num);
        String st = sb.toString();
        char[] arr = st.toCharArray();      //将字符串转换为字符数组,用toCharArray方法
        for (int i = 0; i < arr.length; i++) {
            int t = r.nextInt(arr.length);
            char temp = arr[i];
            arr[i] = arr[t];
            arr[t] = temp;
        }
        String code = new String(arr);
        return code;
    }
//    查询用户的密码的方法
    public static String queryPassword(ArrayList<User> list,String userName) {
        for (int i = 0; i < list.size(); i++) {
            if(list.get(i).getUserName().equals(userName)){
                return list.get(i).getPassword();
            }
        }
        return null;
    }
//    忘记密码的方法
    public static void forgetPassword(ArrayList<User> list) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入用户名：");
        String userName = sc.next();
        if(isExistUsername(list,userName)){
            System.out.println("用户名存在,请输入身份证号码：");
            String idNumber = sc.next();
            System.out.println("请输入手机号：");
            String phoneNumber = sc.next();
            if(isSameIdNumberAndPhoneNumber(list,userName,idNumber,phoneNumber)){
                System.out.println("身份证号码和手机号码一致");
                System.out.println("请输入新密码：");
                String newPassword = sc.next();
                updatePassword(list,userName,newPassword);
            }
            else
                System.out.println("账号信息不匹配，修改失败");
        }
        else{
            System.out.println("用户名不存在注册");
            return;
        }
    }
//    判断用户的身份证号码和手机号码是否一致
    public static boolean isSameIdNumberAndPhoneNumber(ArrayList<User> list,String userName,String idNumber,String phoneNumber) {
        for (int i = 0; i < list.size(); i++) {
            if(list.get(i).getUserName().equals(userName)){
                if(list.get(i).getIdNumber().equals(idNumber) && list.get(i).getPhoneNumber().equals(phoneNumber)){
                    return true;
                }
            }
        }
        return false;
    }
//    修改用户的密码的方法
    public static void updatePassword(ArrayList<User> list,String userName,String newPassword) {
        for (int i = 0; i < list.size(); i++) {
            if(list.get(i).getUserName().equals(userName)){
                list.get(i).setPassword(newPassword);
                System.out.println("密码修改成功");
            }
        }
    }
}

