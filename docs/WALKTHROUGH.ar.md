[English](WALKTHROUGH.md) | **العربية**

<div dir="rtl">

# شرح الكود: أدوات كلمات المرور

هذا الملف يشرح `src/PasswordServices.java` دالة دالة.

| الدالة | وظيفتها |
|---|---|
| `main` | تعرض القائمة وتنفذ الخيار اللي يختاره المستخدم |
| `generatePasswords` | تولّد 3 كلمات مرور عشوائية |
| `printPasswords(String[])` | تطبع كلمات المرور |
| `printPasswords(String[], int[])` | تطبع كل كلمة مرور مع قوتها |
| `checkStrength` | تحسب درجة من 0 إلى 5، **وهذي جزئيتي في مشروع الفريق** |
| `printStrength` | تحوّل الدرجة لرسالة |

---

## 1. الدالة `main`: القائمة

</div>

```java
do {
    System.out.println("To generate passwords, please enter 1.");
    ...
    menu = input.nextInt();
    switch (menu){
        case 0: ...
        case 1: ...
        case 2: ...
        case 3: ...
        default:
            System.out.println("Error: Invalid entry");
    }
} while (menu != 0);
```

<div dir="rtl">

- حلقة **`do-while`** تتنفذ مرة وحدة على الأقل، فالقائمة تطلع دايماً، وتتكرر لين يدخل المستخدم `0`.
- **`switch`** ينقل التنفيذ للـ `case` اللي يطابق الرقم. و`default` للأرقام الثانية كلها.

### الخيار 1: توليد كلمات مرور

</div>

```java
lenght = input.nextDouble();
if(lenght<=0 || lenght%1 !=0){
    System.out.println("Length must be a positive whole number.");
}
else{
    pass = generatePasswords(lenght);
    printPasswords(pass);
}
```

<div dir="rtl">

الطول ينقرأ كـ `double` عشان البرنامج يقدر يتحقق من شيئين:
- `lenght <= 0` يعني الرقم مو موجب.
- `lenght % 1 != 0` يعني فيه كسر عشري. مثلاً `7.5 % 1` يطلع `0.5`.

إذا تحقق واحد منهم، الطول ينرفض. وإذا لا، تتولد كلمات المرور وتنطبع.

### الخيار 2: فحص كلمة مرور

</div>

```java
input.nextLine();
String userPass = input.nextLine();
userPassStrenght = checkStrength(userPass);
printStrength(userPassStrenght);
```

<div dir="rtl">

أول `nextLine()` مهم. بعد `nextInt()` يظل زر Enter معلق في المدخلات، وهذا السطر ينظفه. ولو ما كان موجود، البرنامج بيقرأ كلمة مرور فاضية. واستخدام `nextLine()` بعد يسمح بكلمات مرور فيها مسافات.

### الخيار 3: توليد وفحص

</div>

```java
pass = generatePasswords(lenght);
passStrenght = new int[pass.length];
for (int i = 0; i < pass.length; i++) {
    passStrenght[i] = checkStrength(pass[i]);
}
printPasswords(pass, passStrenght);
```

<div dir="rtl">

هنا **مصفوفتين متوازيتين**: `pass[i]` فيها كلمة المرور، و`passStrenght[i]` فيها درجتها. وبعدها النسخة الثانية من `printPasswords` تطبعهم مع بعض.

---

## 2. الدالة `generatePasswords`

</div>

```java
public static String[] generatePasswords(double len){
    String possibleCharacters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"+"abcdefghijklmnopqrstuvwxyz"+"0123456789"+"!@#$%^&*()-_+=<>?/";
    String[] passwords = new String[3];

    for (int i = 0; i < 3; i++) {
        StringBuilder password = new StringBuilder();
        for (int j = 0; j < len; j++) {
            int index = (int) (Math.random() * possibleCharacters.length());
            password.append(possibleCharacters.charAt(index));
        }
        passwords[i] = password.toString();
    }
    return passwords;
}
```

<div dir="rtl">

خطوة خطوة:
1. `possibleCharacters` فيها كل الأحرف المسموحة، ومجموعها 80 حرف.
2. **الحلقة الخارجية** تدور 3 مرات، كل دورة لكلمة مرور.
3. **الحلقة الداخلية** تضيف حرف في كل خطوة لين يكتمل الطول.
4. `Math.random()` يعطي رقم من 0.0 إلى أقل من 1.0. نضربه في عدد الأحرف ونحوله لـ `int`، فيطلع رقم عشوائي من 0 إلى 79.
5. `charAt(index)` ياخذ الحرف اللي في هذا المكان، و`append` يضيفه لكلمة المرور.
6. استخدمنا **`StringBuilder`** لأن الإضافة على `String` عادي داخل حلقة تسوي نص جديد كل مرة، بينما `StringBuilder` يعدل على نفس الكائن، فيكون أسرع.

---

## 3. الدالة `printPasswords`: التحميل الزائد

</div>

```java
public static void printPasswords(String[] passwords){
    System.out.println("Here are a few options:");
    for (String password : passwords) {
        System.out.println(password);
    }
}

public static void printPasswords(String[] passwords, int[] scores){
    for (int i = 0; i < passwords.length; i++) {
        System.out.println(passwords[i] + " ");
        printStrength(scores[i]);
    }
}
```

<div dir="rtl">

دالتين **بنفس الاسم بس البراميترات مختلفة**، وهذا اسمه **Overloading**. وجافا تختار الصح حسب اللي ترسله لها:
- `printPasswords(pass)` تستدعي النسخة الأولى، في الخيار 1.
- `printPasswords(pass, passStrenght)` تستدعي النسخة الثانية، في الخيار 3.

النسخة الأولى تستخدم **حلقة for المحسّنة** `for (String password : passwords)`، وهي تمر على كل عنصر بدون ما تحتاج رقم index.

---

## 4. الدالة `checkStrength`: جزئيتي

</div>

```java
public static int checkStrength(String password) {
    int score = 0;
    boolean hasUppercase = false, hasLowercase = false, hasNumber = false, hasSymbol = false;

    for (char ch : password.toCharArray()){
        if (Character.isUpperCase(ch))
            hasUppercase = true;
        else if (Character.isLowerCase(ch))
            hasLowercase = true;
        else if (Character.isDigit(ch))
            hasNumber = true;
        else if ("!@#$%^&*()-_=<>?/".indexOf(ch) != -1)
            hasSymbol = true;
    }

    if (hasUppercase) score++;
    if (hasLowercase) score++;
    if (hasNumber) score++;
    if (hasSymbol) score++;
    if (password.length() >= 8) score++;

    return score;
}
```

<div dir="rtl">

**الجزء الأول: فحص كل حرف.**
- `toCharArray()` يحوّل كلمة المرور لمصفوفة أحرف، عشان الحلقة تفحصها حرف حرف.
- عندنا أربع **علامات** (Flags) من نوع `boolean`، تبدأ كلها `false`. ولما نلقى حرف من نوع معين، تصير علامته `true`.
- `Character.isUpperCase` و`isLowerCase` و`isDigit` دوال جاهزة في جافا.
- وللرموز، `indexOf(ch)` يدور على الحرف داخل نص الرموز، ويرجّع `-1` إذا ما لقاه.

**الجزء الثاني: حساب الدرجة.** كل علامة قيمتها `true` تضيف نقطة، والطول 8 أو أكثر يضيف نقطة زيادة. فأعلى درجة 5.

**ليش استخدمت علامات بدل ما أعد مباشرة؟** كلمة مرور مثل `AAAA` فيها أربع أحرف كبيرة، بس المفروض تاخذ **نقطة وحدة** بس على الأحرف الكبيرة. العلامة تسجل **هل** النوع موجود، مو كم مرة تكرر.

**مثال:** `Hello123!`

| الشرط | النتيجة |
|---|---|
| حرف كبير (`H`) | ✔ +1 |
| حرف صغير (`ello`) | ✔ +1 |
| رقم (`123`) | ✔ +1 |
| رمز (`!`) | ✔ +1 |
| الطول 8 أو أكثر (9 أحرف) | ✔ +1 |
| **المجموع** | **5، قوية جداً** |

---

## 5. الدالة `printStrength`

</div>

```java
public static void printStrength(int score){
    if (score == 1 || score ==2)
        System.out.println("This is a weak password, you should find a new one!");
    else if (score == 3)
        System.out.println("This is a medium password, try making it better");
    else if (score == 4)
        System.out.println("This is a good password, but you can still do better.");
    else if(score ==5)
        System.out.println("This is a very good password!");
}
```

<div dir="rtl">

سلسلة `if / else if` تحوّل الرقم لرسالة. ولو الدرجة 0، مثلاً لو كلمة المرور فاضية، ما ينطبع شي. وهذي من أفكار التطوير المذكورة في الـ README.

---

## 6. مسار البرنامج

</div>

```
البداية ──► عرض القائمة ──► قراءة الاختيار
                ▲                │
                │     ┌──────────┼───────────┬────────────┐
                │     1          2           3            0
                │     │          │           │            │
                │ تحقق من    قراءة كلمة   تحقق من       النهاية
                │  الطول      المرور       الطول
                │     │          │           │
                │   توليد   checkStrength  توليد + checkStrength لكل وحدة
                │     │          │           │
                └── طباعة ◄──  طباعة ◄──   طباعة
```
