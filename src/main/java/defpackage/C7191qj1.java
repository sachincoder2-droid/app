package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.BitmapFactory;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import androidx.core.content.FileProvider;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import com.getmaya.android.agentic.HunterSttNative;
import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;
import org.tensorflow.lite.DataType;
import org.tensorflow.lite.Interpreter;

/* JADX INFO: renamed from: qj1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C7191qj1 implements OU, InterfaceC6916pi, InterfaceC4075f60 {
    public static volatile long R = 0;
    public static volatile InterfaceC0139Bi0 S = null;
    public static volatile boolean U = false;
    public static long V = 0;
    public static String W = "";
    public static AbstractC1120Kt1 X = null;
    public static PV2 Y = null;
    public static String Z = "";
    public static AbstractC1120Kt1 a0;
    public static volatile C1577Pe c0;
    public final /* synthetic */ int O;
    public static final C7191qj1 P = new C7191qj1(1);
    public static final C7191qj1 Q = new C7191qj1(2);
    public static final C7191qj1 T = new C7191qj1(7);
    public static final C7191qj1 b0 = new C7191qj1(8);
    public static final C7191qj1 d0 = new C7191qj1(11);
    public static final C7191qj1 e0 = new C7191qj1(13);
    public static final C5407k5 f0 = new C5407k5(25);
    public static final C5407k5 g0 = new C5407k5(26);
    public static final C7191qj1 h0 = new C7191qj1(15);

    public /* synthetic */ C7191qj1(int i) {
        this.O = i;
    }

    public static String A(OJ1 oj1, int i, List list) {
        boolean z;
        int i2 = i & 63;
        int i3 = i >> 6;
        int i4 = i3 & 63;
        int[] iArr = oj1.a;
        int i5 = iArr[i2];
        int i6 = i5 & 7;
        StringBuilder sb = new StringBuilder();
        int i7 = (i >> 15) & 3;
        if (i7 == 3) {
            sb.append((i3 & 7) == 6 ? "O-O" : "O-O-O");
        } else {
            boolean z2 = true;
            boolean z3 = iArr[i4] != 0 || i7 == 2;
            if (i6 != 1) {
                sb.append("  NBRQK".charAt(i6));
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    int iIntValue = ((Number) obj).intValue();
                    if (iIntValue != i && ((iIntValue >> 6) & 63) == i4 && iArr[iIntValue & 63] == i5) {
                        arrayList.add(obj);
                    }
                }
                if (!arrayList.isEmpty()) {
                    if (arrayList.isEmpty()) {
                        z = false;
                        break;
                    }
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                        if ((((Number) it.next()).intValue() & 7) == (i & 7)) {
                            z = true;
                            break;
                        }
                    }
                    if (arrayList.isEmpty()) {
                        z2 = false;
                        break;
                    }
                    Iterator it2 = arrayList.iterator();
                    do {
                        if (!it2.hasNext()) {
                            z2 = false;
                            break;
                        }
                    } while (((((Number) it2.next()).intValue() & 63) >> 3) != (i2 >> 3));
                    if (!z) {
                        sb.append((char) ((i & 7) + 97));
                    } else if (z2) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append((char) ((i & 7) + 97));
                        sb2.append((char) ((i2 >> 3) + 49));
                        sb.append(sb2.toString());
                    } else {
                        sb.append((char) ((i2 >> 3) + 49));
                    }
                }
            } else if (z3) {
                sb.append((char) ((i & 7) + 97));
            }
            if (z3) {
                sb.append('x');
            }
            char c = (char) ((i3 & 7) + 97);
            char c2 = (char) ((i4 >> 3) + 49);
            StringBuilder sb3 = new StringBuilder();
            sb3.append(c);
            sb3.append(c2);
            sb.append(sb3.toString());
            int i8 = (i >> 12) & 7;
            if (i8 != 0) {
                sb.append('=');
                sb.append("  NBRQK".charAt(i8));
            }
        }
        oj1.h(i);
        if (oj1.e()) {
            sb.append(oj1.g().isEmpty() ? '#' : '+');
        }
        oj1.m();
        return sb.toString();
    }

    public static C1849Ru B(byte[] bArr) {
        int length = bArr.length;
        AbstractC0762Hi.i(bArr.length, 0, length);
        return new C1849Ru(AbstractC0450Ei.r(bArr, 0, length));
    }

    public static /* synthetic */ String C(OJ1 oj1, int i) {
        return A(oj1, i, oj1.g());
    }

    public static InterfaceC7734sl1 D(Context context) {
        Object nu1;
        C7642sQ2 c7642sQ2;
        Object nu2;
        try {
            String[] list = context.getAssets().list("wakeword");
            nu1 = Boolean.valueOf(list != null && AbstractC0450Ei.k(list, "maya_name.tflite"));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        if (((Boolean) nu1).booleanValue()) {
            Interpreter.Options optionsD = C2215Vh1.a.d(1);
            ArrayList arrayList = new ArrayList(3);
            try {
                Interpreter interpreterA = C7374rQ2.a(context, "wakeword/".concat("maya_name.tflite"), optionsD);
                arrayList.add(interpreterA);
                DataType dataType = DataType.FLOAT32;
                if (Arrays.equals(interpreterA.getInputTensor(0).shape(), new int[]{1, 25, 96}) && Arrays.equals(interpreterA.getOutputTensor(0).shape(), new int[]{1, 1}) && interpreterA.getInputTensor(0).dataType() == dataType && interpreterA.getOutputTensor(0).dataType() == dataType) {
                    Interpreter interpreterA2 = C7374rQ2.a(context, "wakeword/melspectrogram.tflite", optionsD);
                    arrayList.add(interpreterA2);
                    Interpreter interpreterA3 = C7374rQ2.a(context, "wakeword/embedding_model.tflite", optionsD);
                    arrayList.add(interpreterA3);
                    interpreterA2.resizeInput(0, new int[]{1, 1760});
                    interpreterA2.allocateTensors();
                    c7642sQ2 = new C7642sQ2(interpreterA2, interpreterA3, interpreterA, interpreterA, null, null, null);
                } else {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((Interpreter) it.next()).close();
                    }
                    c7642sQ2 = null;
                }
            } catch (Throwable unused) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((Interpreter) it2.next()).close();
                }
            }
        } else {
            c7642sQ2 = null;
        }
        C7199ql1 c7199ql1 = c7642sQ2 != null ? new C7199ql1(c7642sQ2) : null;
        if (c7199ql1 != null) {
            return c7199ql1;
        }
        try {
            nu2 = new C7466rl1(context);
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        if (nu2 instanceof NU1) {
            nu2 = null;
        }
        C7466rl1 c7466rl1 = (C7466rl1) nu2;
        if (c7466rl1 == null || c7466rl1.a.a == null) {
            return null;
        }
        return c7466rl1;
    }

    /* JADX WARN: Code duplicated, block: B:219:0x01bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:? A[LOOP:6: B:73:0x01a9->B:220:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:75:0x01af  */
    public static String F(GS2 gs2, String str) {
        StringBuilder sb;
        ArrayList<String> arrayList;
        String str2;
        StringBuilder sb2;
        Iterator it;
        StringBuilder sb3 = new StringBuilder();
        if (!AbstractC8011tn2.o(str)) {
            sb3.append(AbstractC5868ln2.s0(str).toString());
            sb3.append('\n');
        }
        sb3.append("PAGE: \"");
        String strB = gs2.b;
        if (AbstractC8011tn2.o(strB)) {
            strB = gs2.b();
        }
        sb3.append(H(strB));
        sb3.append("\" - ");
        sb3.append(gs2.b());
        String str3 = gs2.d;
        if (str3.length() > 0 && !str3.equals("complete")) {
            sb3.append(" (abhi load ho raha hai)");
        }
        sb3.append('\n');
        ArrayList<C4973iS2> arrayList2 = new ArrayList();
        List list = gs2.f;
        for (Object obj : list) {
            if (((C4973iS2) obj).b()) {
                arrayList2.add(obj);
            }
        }
        ArrayList<C4973iS2> arrayList3 = new ArrayList();
        for (Object obj2 : list) {
            if (((C4973iS2) obj2).c() == 4) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : list) {
            if (((C4973iS2) obj3).c() == 5) {
                arrayList4.add(obj3);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj4 : arrayList2) {
            if (Q((C4973iS2) obj4, gs2) != null) {
                arrayList5.add(obj4);
            }
        }
        int iF = PU0.f(AbstractC7088qM.r(arrayList3, 10));
        if (iF < 16) {
            iF = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iF);
        for (C4973iS2 c4973iS2 : arrayList3) {
            linkedHashMap.put(Integer.valueOf(c4973iS2.a), AbstractC0015Ad0.a(c4973iS2, gs2));
        }
        ArrayList arrayList6 = new ArrayList();
        if (!arrayList5.isEmpty()) {
            arrayList6.add("PROTECTED fields (" + AbstractC6552oM.Q(arrayList5, ", ", null, null, C7091qM2.p0, 30) + ") user khud bharega - inki value kabhi mat poochho, mat bolo, aur kabhi mat bharo.");
        }
        if (!arrayList2.isEmpty()) {
            for (C4973iS2 c4973iS3 : arrayList2) {
                C9030xc0 c9030xc0 = C9030xc0.a;
                if (C9030xc0.c(c4973iS3)) {
                    arrayList6.add("PASSWORD: user khud bole tabhi web_fill karo, aur use kabhi dohrana mat. Nahi bola to user ko bolo field pe tap karke apne password manager (autofill) se bhar le.");
                    break;
                }
            }
        }
        Set set = AbstractC0015Ad0.a;
        Set set2 = AbstractC6043mS2.a;
        if (AbstractC6043mS2.a(gs2.a).equals("accounts.google.com")) {
            arrayList6.add("GOOGLE SIGN-IN is browser ke andar nahi chalta (Google embedded browser ko mana karta hai). User se poochho 'Chrome me kholun?'; haan pe web_open(in_chrome=true). Chrome me main sirf normal screen tools se madad kar sakti hun.");
            break;
        }
        Collection collectionValues = linkedHashMap.values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            Iterator it2 = collectionValues.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (((C9571zd0) it2.next()).a == 3) {
                    }
                } else if (!arrayList4.isEmpty()) {
                    it = arrayList4.iterator();
                    while (it.hasNext()) {
                        if (AbstractC0015Ad0.b((C4973iS2) it.next())) {
                        }
                    }
                }
                arrayList6.add("GOOGLE SIGN-IN is browser ke andar nahi chalta (Google embedded browser ko mana karta hai). User se poochho 'Chrome me kholun?'; haan pe web_open(in_chrome=true). Chrome me main sirf normal screen tools se madad kar sakti hun.");
                break;
            }
        }
        if (!arrayList4.isEmpty()) {
            it = arrayList4.iterator();
            while (it.hasNext()) {
                if (AbstractC0015Ad0.b((C4973iS2) it.next())) {
                    arrayList6.add("GOOGLE SIGN-IN is browser ke andar nahi chalta (Google embedded browser ko mana karta hai). User se poochho 'Chrome me kholun?'; haan pe web_open(in_chrome=true). Chrome me main sirf normal screen tools se madad kar sakti hun.");
                    break;
                }
            }
        }
        int i = gs2.h;
        if (i > 0) {
            arrayList6.add("Is page pe " + i + " frame hai jiske andar ke fields mujhe nahi dikhte (aksar payment ka card box) - wo user khud bharega.");
        }
        if (list.isEmpty()) {
            arrayList6.add("Is page pe koi field ya button nahi mila.");
        }
        StringBuilder sb4 = new StringBuilder();
        String str4 = "(bina naam)";
        if (!arrayList2.isEmpty()) {
            sb4.append("FIELDS (web_fill id + text):\n");
            for (C4973iS2 c4973iS4 : AbstractC6552oM.l0(arrayList2, 40)) {
                StringBuilder sb5 = new StringBuilder("#");
                String str5 = str4;
                sb5.append(c4973iS4.a);
                sb5.append(' ');
                String str6 = c4973iS4.c;
                if (AbstractC8011tn2.o(str6)) {
                    str6 = c4973iS4.b;
                }
                sb5.append(str6);
                sb5.append(" \"");
                String strA = c4973iS4.a();
                if (AbstractC8011tn2.o(strA)) {
                    strA = str5;
                }
                sb5.append(H(strA));
                sb5.append('\"');
                if (c4973iS4.o) {
                    sb5.append(" *zaroori");
                }
                if (c4973iS4.q || c4973iS4.r) {
                    sb5.append(" (band)");
                }
                sb5.append(" = ");
                EnumC8762wc0 enumC8762wc0Q = Q(c4973iS4, gs2);
                ArrayList arrayList7 = arrayList6;
                boolean z = c4973iS4.m;
                if (enumC8762wc0Q != null) {
                    sb5.append("PROTECTED (");
                    sb5.append(enumC8762wc0Q.O);
                    sb5.append("): user khud bharega");
                    sb5.append(z ? " [bhara hua]" : " [khaali]");
                } else {
                    C9030xc0 c9030xc1 = C9030xc0.a;
                    if (C9030xc0.c(c4973iS4)) {
                        sb5.append("PASSWORD ");
                        sb5.append(z ? "[bhara hua]" : "[khaali]");
                    } else {
                        if (c4973iS4.c() == 2) {
                            sb5.append(AbstractC2894ag3.b(c4973iS4.n, Boolean.TRUE) ? "[x]" : "[ ]");
                        } else {
                            sb2 = sb3;
                            if (c4973iS4.c() == 3) {
                                List list2 = c4973iS4.w;
                                String str7 = (String) AbstractC6552oM.L(c4973iS4.x, list2);
                                if (str7 == null) {
                                    str7 = "";
                                }
                                sb5.append(c4973iS4.e() ? AbstractC6079mb1.e("\"", H(str7), "\"") : "khaali");
                                if (!list2.isEmpty()) {
                                    sb5.append(" | options: ");
                                    sb5.append(AbstractC6552oM.Q(AbstractC6552oM.l0(list2, 12), ", ", null, null, C7091qM2.o0, 30));
                                    if (list2.size() > 12) {
                                        sb5.append(" (+");
                                        sb5.append(list2.size() - 12);
                                        sb5.append(")");
                                    }
                                }
                            } else {
                                String str8 = c4973iS4.l;
                                if (AbstractC8011tn2.o(str8)) {
                                    sb5.append("khaali");
                                } else {
                                    sb5.append('\"');
                                    sb5.append(H(AbstractC5868ln2.p0(80, str8)));
                                    sb5.append('\"');
                                }
                            }
                        }
                        sb4.append(sb5.toString());
                        sb4.append('\n');
                        str4 = str5;
                        arrayList6 = arrayList7;
                        sb3 = sb2;
                    }
                }
                sb2 = sb3;
                sb4.append(sb5.toString());
                sb4.append('\n');
                str4 = str5;
                arrayList6 = arrayList7;
                sb3 = sb2;
            }
            sb = sb3;
            arrayList = arrayList6;
            str2 = str4;
            if (arrayList2.size() > 40) {
                sb4.append("(+");
                sb4.append(arrayList2.size() - 40);
                sb4.append(" aur fields)\n");
            }
        } else {
            sb = sb3;
            arrayList = arrayList6;
            str2 = "(bina naam)";
        }
        if (!arrayList3.isEmpty()) {
            sb4.append("BUTTONS (web_click; FINAL = web_submit):\n");
            for (C4973iS2 c4973iS5 : AbstractC6552oM.l0(arrayList3, 25)) {
                C9571zd0 c9571zd0 = (C9571zd0) linkedHashMap.get(Integer.valueOf(c4973iS5.a));
                StringBuilder sb6 = new StringBuilder("#");
                sb6.append(c4973iS5.a);
                sb6.append(" \"");
                String strA2 = c4973iS5.a();
                if (AbstractC8011tn2.o(strA2)) {
                    strA2 = str2;
                }
                sb6.append(H(strA2));
                sb6.append('\"');
                if (c4973iS5.q) {
                    sb6.append(" (disabled)");
                }
                if (c9571zd0 != null) {
                    if (c9571zd0.a == 3) {
                        sb6.append(" = GOOGLE sign-in: yahan nahi chalega");
                    } else if (c9571zd0.a() && c9571zd0.b) {
                        sb6.append(" = FINAL: web_submit, pehle user ki haan");
                    } else if (c9571zd0.a()) {
                        sb6.append(" = FINAL (cash on delivery: bina poochhe daba sakti ho)");
                    }
                }
                sb4.append(sb6.toString());
                sb4.append('\n');
            }
            if (arrayList3.size() > 25) {
                sb4.append("(+");
                sb4.append(arrayList3.size() - 25);
                sb4.append(" aur buttons)\n");
            }
        }
        if (!arrayList4.isEmpty()) {
            sb4.append("LINKS (web_click): ");
            sb4.append(AbstractC6552oM.Q(AbstractC6552oM.l0(arrayList4, 20), " | ", null, null, new C2316Wg2(gs2, 15), 30));
            if (arrayList4.size() > 20) {
                sb4.append(" (+");
                sb4.append(arrayList4.size() - 20);
                sb4.append(")");
            }
            sb4.append('\n');
        }
        StringBuilder sb7 = new StringBuilder(sb);
        for (String str9 : arrayList) {
            sb7.append("NOTE: ");
            sb7.append(str9);
            sb7.append('\n');
        }
        int length = ((3800 - sb7.length()) - sb4.length()) - 14;
        if (length < 300) {
            sb7.append((CharSequence) sb4);
            return AbstractC5868ln2.u0(AbstractC5868ln2.p0(3800, sb7.toString())).toString();
        }
        sb7.append((CharSequence) sb4);
        String str10 = gs2.e;
        if (!AbstractC8011tn2.o(str10)) {
            sb7.append("PAGE TEXT: ");
            sb7.append(AbstractC5868ln2.p0(length, str10));
            sb7.append('\n');
        }
        return AbstractC5868ln2.u0(sb7.toString()).toString();
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0146  */
    public static List G(OJ1 oj1, String str, ArrayList arrayList) {
        int iK;
        int iK2;
        int i;
        String strR = AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC5868ln2.s0(str).toString(), "!", "", false), "?", "", false), "+", "", false), "#", "", false);
        int length = strR.length();
        Q50 q50 = Q50.O;
        if (length == 0) {
            return q50;
        }
        String strReplace = strR.replace('0', 'O').replace('o', 'O');
        Locale locale = Locale.ROOT;
        String upperCase = strReplace.toUpperCase(locale);
        if (upperCase.equals("O-O") || upperCase.equals("OO")) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                int iIntValue = ((Number) obj).intValue();
                if (((iIntValue >> 15) & 3) == 3 && ((iIntValue >> 6) & 7) == 6) {
                    arrayList2.add(obj);
                }
            }
            return arrayList2;
        }
        if (upperCase.equals("O-O-O") || upperCase.equals("OOO")) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : arrayList) {
                int iIntValue2 = ((Number) obj2).intValue();
                if (((iIntValue2 >> 15) & 3) == 3 && ((iIntValue2 >> 6) & 7) == 2) {
                    arrayList3.add(obj2);
                }
            }
            return arrayList3;
        }
        int iK3 = AbstractC5868ln2.K(strR, '=', 0, false, 6);
        if (iK3 >= 0) {
            Character chH = AbstractC5868ln2.H(iK3 + 1, strR);
            iK = AbstractC5868ln2.K("  NBRQK", chH != null ? Character.toUpperCase(chH.charValue()) : ' ', 0, false, 6);
            if (iK < 0) {
                iK = 0;
            }
            if (iK < 2 || iK > 5) {
                return q50;
            }
            strR = strR.substring(0, iK3);
        } else if (strR.length() >= 3 && AbstractC5868ln2.y("NBRQ", Character.toUpperCase(AbstractC5868ln2.N(strR))) && Character.isDigit(strR.charAt(strR.length() - 2))) {
            iK = AbstractC5868ln2.K("  NBRQK", Character.toUpperCase(AbstractC5868ln2.N(strR)), 0, false, 6);
            strR = AbstractC5868ln2.B(1, strR);
        } else {
            iK = 0;
        }
        if (strR.length() > 0 && AbstractC5868ln2.y("NBRQK", strR.charAt(0))) {
            iK2 = AbstractC5868ln2.K("  NBRQK", strR.charAt(0), 0, false, 6);
            strR = strR.substring(1);
        } else if (strR.length() <= 0 || !AbstractC5868ln2.y("nrqk", strR.charAt(0)) || strR.length() < 3) {
            iK2 = 1;
        } else {
            iK2 = AbstractC5868ln2.K("  NBRQK", Character.toUpperCase(strR.charAt(0)), 0, false, 6);
            strR = strR.substring(1);
        }
        String strR2 = AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(strR, "x", "", false), "X", "", false), ":", "", false), "-", "", false);
        if (strR2.length() < 2) {
            return q50;
        }
        String strQ0 = AbstractC5868ln2.q0(2, strR2);
        int i2 = -1;
        if (strQ0.length() != 2) {
            i = -1;
        } else {
            int lowerCase = Character.toLowerCase(strQ0.charAt(0)) - 'a';
            int iCharAt = strQ0.charAt(1) - '1';
            if (lowerCase < 0 || lowerCase >= 8 || iCharAt < 0 || iCharAt >= 8) {
                i = -1;
            } else {
                i = (iCharAt * 8) + lowerCase;
            }
        }
        if (i < 0) {
            return q50;
        }
        String lowerCase2 = AbstractC5868ln2.B(2, strR2).toLowerCase(locale);
        int length2 = lowerCase2.length();
        int i3 = -1;
        for (int i4 = 0; i4 < length2; i4++) {
            char cCharAt = lowerCase2.charAt(i4);
            if ('a' <= cCharAt && cCharAt < 'i') {
                i2 = cCharAt - 'a';
            } else {
                if ('1' > cCharAt || cCharAt >= '9') {
                    return q50;
                }
                i3 = cCharAt - '1';
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList) {
            int iIntValue3 = ((Number) obj3).intValue();
            int i5 = iIntValue3 & 63;
            if (((iIntValue3 >> 6) & 63) == i && (oj1.a[i5] & 7) == iK2 && ((iIntValue3 >> 15) & 3) != 3 && (i2 < 0 || (iIntValue3 & 7) == i2)) {
                if (i3 < 0 || (i5 >> 3) == i3) {
                    if ((iK == 0 && ((iIntValue3 >> 12) & 7) == 0) || ((iK != 0 && ((iIntValue3 >> 12) & 7) == iK) || (iK == 0 && iK2 == 1 && ((iIntValue3 >> 12) & 7) != 0))) {
                        arrayList4.add(obj3);
                    }
                }
            }
        }
        return arrayList4;
    }

    public static String H(String str) {
        return AbstractC5868ln2.s0(str.replace('\"', '\'').replace('\n', ' ')).toString();
    }

    public static String I(ArrayList arrayList, int i) {
        String strQ = AbstractC6552oM.Q(AbstractC6552oM.l0(arrayList, i), "; ", null, null, WR.s0, 30);
        return arrayList.size() > i ? AbstractC0707Gu0.l(arrayList.size() - i, strQ, " (aur ", ")") : strQ;
    }

    public static String J(int i, String str) {
        if (str == null || AbstractC8011tn2.o(str)) {
            return "<<khaali>>";
        }
        StringBuilder sb = new StringBuilder(Math.min(str.length(), i) + 8);
        boolean z = false;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '[' || cCharAt == ']' || cCharAt == '<' || cCharAt == '>' || cCharAt == '\"' || cCharAt == 8220 || cCharAt == 8221 || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t') {
                cCharAt = ' ';
            }
            if (cCharAt == ' ') {
                if (!z && sb.length() > 0) {
                    sb.append(' ');
                }
                z = true;
            } else {
                sb.append(cCharAt);
                z = false;
            }
            if (sb.length() >= i) {
                break;
            }
        }
        String strL = AbstractC6494o8.l(sb);
        if (strL.length() >= i) {
            strL = strL.concat("…");
        }
        return AbstractC6079mb1.e("<<", strL, ">>");
    }

    public static String L(InterfaceC1002Jq interfaceC1002Jq) {
        if (interfaceC1002Jq instanceof C0898Iq) {
            return AbstractC6079mb1.e("Ye ", ((C0898Iq) interfaceC1002Jq).O.O, " wala field hai (keyboard ne bataya) - ise main nahi bharti. User ko bolo ye field wo khud bhare (value bolne ko mat kaho).");
        }
        if (interfaceC1002Jq.equals(C8289uq0.d0)) {
            return "Ye password / PIN wala field hai (keyboard ne bataya), aur is screen pe field ka naam nahi dikhta - ise main nahi bharti. User ko bolo ye field wo khud bhare (value bolne ko mat kaho).";
        }
        if (interfaceC1002Jq.equals(C1799Rh1.Q)) {
            return "";
        }
        throw new C6288nN();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static YS M(String str) {
        Object next;
        String strReplace = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT).replace('-', '_').replace(' ', '_');
        C5954m70 c5954m70 = YS.Y;
        C2974b0 c2974b0K = AbstractC0707Gu0.k(c5954m70, c5954m70);
        do {
            if (!c2974b0K.hasNext()) {
                next = null;
                break;
            }
            next = c2974b0K.next();
        } while (!AbstractC2894ag3.b(((YS) next).O, strReplace));
        YS ys = (YS) next;
        if (ys != null) {
            return ys;
        }
        switch (strReplace.hashCode()) {
            case -1884266413:
                if (!strReplace.equals("stories")) {
                    return null;
                }
                return YS.U;
            case -1629692420:
                if (!strReplace.equals("reel_idea")) {
                    return null;
                }
                return YS.S;
            case -1442887420:
                if (!strReplace.equals("image_post")) {
                    return null;
                }
                return YS.R;
            case -903148681:
                if (!strReplace.equals("shorts")) {
                    return null;
                }
                return YS.S;
            case -899647262:
                if (!strReplace.equals("slides")) {
                    return null;
                }
                return YS.T;
            case -892481938:
                if (!strReplace.equals("static")) {
                    return null;
                }
                return YS.R;
            case -892481550:
                if (!strReplace.equals("status")) {
                    return null;
                }
                return YS.U;
            case -732377866:
                if (!strReplace.equals("article")) {
                    return null;
                }
                return YS.V;
            case 3026850:
                if (!strReplace.equals("blog")) {
                    return null;
                }
                return YS.V;
            case 3343799:
                if (!strReplace.equals("mail")) {
                    return null;
                }
                return YS.W;
            case 3496474:
                if (!strReplace.equals("reel")) {
                    return null;
                }
                return YS.S;
            case 90163987:
                if (!strReplace.equals("carousels")) {
                    return null;
                }
                return YS.T;
            case 94005370:
                if (!strReplace.equals("brief")) {
                    return null;
                }
                return YS.V;
            case 106642994:
                if (!strReplace.equals("photo")) {
                    return null;
                }
                return YS.R;
            case 106855379:
                if (!strReplace.equals("posts")) {
                    return null;
                }
                return YS.R;
            case 108390809:
                if (!strReplace.equals("reels")) {
                    return null;
                }
                return YS.S;
            case 109413500:
                if (!strReplace.equals("short")) {
                    return null;
                }
                return YS.S;
            case 109526449:
                if (!strReplace.equals("slide")) {
                    return null;
                }
                return YS.T;
            case 112202875:
                if (!strReplace.equals("video")) {
                    return null;
                }
                return YS.S;
            case 552573414:
                if (!strReplace.equals("caption")) {
                    return null;
                }
                return YS.R;
            case 1102578873:
                if (!strReplace.equals("newsletter")) {
                    return null;
                }
                return YS.W;
            default:
                return null;
        }
    }

    public static String O(Context context, String str, byte[] bArr, C7246qx0 c7246qx0) {
        String string;
        UG2 ug2;
        String strT0 = AbstractC5868ln2.t0(AbstractC2951au1.g("[^A-Za-z0-9]+", AbstractC5868ln2.p0(30, str), "_"), '_');
        if (AbstractC8011tn2.o(strT0)) {
            strT0 = "image";
        }
        StringBuilder sbM = AbstractC0094Ax.m("maya_", strT0, "_", System.currentTimeMillis());
        sbM.append(".jpg");
        String string2 = sbM.toString();
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("_display_name", string2);
                contentValues.put("mime_type", "image/jpeg");
                contentValues.put("relative_path", Environment.DIRECTORY_PICTURES + "/Maya");
                Uri uriInsert = context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                if (uriInsert != null) {
                    OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uriInsert);
                    if (outputStreamOpenOutputStream != null) {
                        try {
                            outputStreamOpenOutputStream.write(bArr);
                            AbstractC8254uh3.a(outputStreamOpenOutputStream, null);
                            ug2 = UG2.a;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                AbstractC8254uh3.a(outputStreamOpenOutputStream, th);
                                throw th2;
                            }
                        }
                    } else {
                        ug2 = null;
                    }
                    string = ug2 == null ? null : uriInsert.toString();
                }
            } else {
                File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Maya");
                file.mkdirs();
                File file2 = new File(file, string2);
                AbstractC3946ed0.p(file2, bArr);
                string = file2.getAbsolutePath();
            }
        } catch (Exception unused) {
        }
        if (string == null) {
            return null;
        }
        try {
            ConcurrentHashMap.KeySetView keySetView = AbstractC9121xx0.a;
            if (c7246qx0 == null) {
                c7246qx0 = s(str, bArr);
            }
            AbstractC9121xx0.e(context, new C5283jd(string, c7246qx0, System.currentTimeMillis(), 2));
        } catch (Throwable unused2) {
        }
        return string;
    }

    public static EnumC8762wc0 Q(C4973iS2 c4973iS2, GS2 gs2) {
        C9030xc0 c9030xc0 = C9030xc0.a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : gs2.f) {
            if (((C4973iS2) obj).b()) {
                arrayList.add(obj);
            }
        }
        if (c4973iS2.t >= 0) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (((C4973iS2) obj2).t == c4973iS2.t) {
                    arrayList2.add(obj2);
                }
            }
            arrayList = arrayList2;
        }
        return C9030xc0.b(c4973iS2, arrayList);
    }

    public static void R(SharedPreferences sharedPreferences, int i, long j, String str, String str2) {
        String string = sharedPreferences.getString("trace_why", null);
        long j2 = sharedPreferences.getLong("trace_at_ms", 0L);
        if (!AbstractC2894ag3.b(string, AbstractC6494o8.b(i)) || j - j2 >= 43200000 || j < j2) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            String strB = AbstractC6494o8.b(i);
            editorEdit.putString("trace_why", strB).putLong("trace_at_ms", j).apply();
            StringBuilder sb = new StringBuilder("TTS-LOCAL announce auto-download skipped why=");
            AbstractC0707Gu0.p(sb, strB, " (", str, "): ");
            sb.append(str2);
            try {
                AbstractC3806e6.c(sb.toString());
            } catch (Throwable unused) {
            }
        }
    }

    public static void T(Object obj) {
        B63 b63 = ((W33) obj).zzc;
        if (b63.e) {
            b63.e = false;
        }
    }

    public static final String e(List list) {
        return AbstractC3708dj.j(AbstractC6552oM.Q(AbstractC6552oM.l0(list, 8), ", ", null, null, null, 62), list.size() > 8 ? AbstractC1329Mu.g(" (aur ", list.size() - 8, ")") : "");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0091  */
    /* JADX WARN: Code duplicated, block: B:39:0x0094  */
    /* JADX WARN: Code duplicated, block: B:43:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:25:0x0065->B:45:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0082 -> B:25:0x0065). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0085 -> B:25:0x0065). Please report as a decompilation issue!!! */
    public static final Object g(List list, C7128qW c7128qW, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C5520kW c5520kW;
        List list2;
        C5766lQ1 c5766lQ1;
        Iterator it;
        Throwable th;
        InterfaceC0139Bi0 interfaceC0139Bi0;
        if (interfaceC4174fU instanceof C5520kW) {
            c5520kW = (C5520kW) interfaceC4174fU;
            int i = c5520kW.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5520kW.U = i - Integer.MIN_VALUE;
            } else {
                c5520kW = new C5520kW(interfaceC4174fU);
            }
        } else {
            c5520kW = new C5520kW(interfaceC4174fU);
        }
        Object obj = c5520kW.T;
        Object obj2 = XU.O;
        int i2 = c5520kW.U;
        if (i2 != 0) {
            if (i2 == 1) {
                list2 = (List) c5520kW.R;
                Gg3.i(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = c5520kW.S;
                c5766lQ1 = (C5766lQ1) c5520kW.R;
                try {
                    Gg3.i(obj);
                } catch (Throwable th2) {
                    Object obj3 = c5766lQ1.O;
                    if (obj3 == null) {
                        c5766lQ1.O = th2;
                    } else {
                        AbstractC4887i73.a((Throwable) obj3, th2);
                    }
                }
            }
            while (it.hasNext()) {
                interfaceC0139Bi0 = (InterfaceC0139Bi0) it.next();
                c5520kW.R = c5766lQ1;
                c5520kW.S = it;
                c5520kW.U = 2;
                if (interfaceC0139Bi0.k(c5520kW) == obj2) {
                    return obj2;
                }
            }
            th = (Throwable) c5766lQ1.O;
            if (th == null) {
                return UG2.a;
            }
            throw th;
        }
        Gg3.i(obj);
        ArrayList arrayList = new ArrayList();
        C5788lW c5788lW = new C5788lW(list, arrayList, null);
        c5520kW.R = arrayList;
        c5520kW.U = 1;
        if (c7128qW.a(c5788lW, c5520kW) == obj2) {
            return obj2;
        }
        list2 = arrayList;
        c5766lQ1 = new C5766lQ1();
        it = list2.iterator();
        while (it.hasNext()) {
            interfaceC0139Bi0 = (InterfaceC0139Bi0) it.next();
            c5520kW.R = c5766lQ1;
            c5520kW.S = it;
            c5520kW.U = 2;
            if (interfaceC0139Bi0.k(c5520kW) == obj2) {
                return obj2;
            }
        }
        th = (Throwable) c5766lQ1.O;
        if (th == null) {
            return UG2.a;
        }
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003e  */
    public static C0007Ab0 i(String str) {
        Object nu1;
        JSONArray jSONArrayOptJSONArray;
        String str2;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        ArrayList arrayList;
        try {
            nu1 = new JSONObject(str);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        JSONObject jSONObject = (JSONObject) nu1;
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("people")) == null) {
            return null;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int length = jSONArrayOptJSONArray.length();
        int i = 0;
        boolean z = false;
        while (i < length) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject == null) {
                jSONArray = jSONArrayOptJSONArray;
                z = true;
            } else {
                String strJ = AbstractC0094Ax.j("name", jSONObjectOptJSONObject);
                if (strJ.length() == 0) {
                    jSONArray = jSONArrayOptJSONArray;
                    z = true;
                } else {
                    String strOptString = jSONObjectOptJSONObject.optString("id");
                    if (AbstractC8011tn2.o(strOptString) || !hashSet.add(strOptString)) {
                        String string = UUID.randomUUID().toString();
                        hashSet.add(string);
                        str2 = string;
                        z = true;
                    } else {
                        str2 = strOptString;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("prints");
                    if (jSONArrayOptJSONArray2 == null) {
                        jSONArrayOptJSONArray2 = new JSONArray();
                    }
                    int length2 = jSONArrayOptJSONArray2.length();
                    int i2 = 0;
                    while (i2 < length2) {
                        JSONArray jSONArrayOptJSONArray3 = jSONArrayOptJSONArray2.optJSONArray(i2);
                        if (jSONArrayOptJSONArray3 != null) {
                            int i3 = 128;
                            if (jSONArrayOptJSONArray3.length() == 128) {
                                float[] fArr = new float[128];
                                jSONArray2 = jSONArrayOptJSONArray;
                                int i4 = 0;
                                while (i4 < i3) {
                                    fArr[i4] = (float) jSONArrayOptJSONArray3.optDouble(i4, Double.NaN);
                                    i4++;
                                    arrayList3 = arrayList3;
                                    i3 = 128;
                                }
                                ArrayList arrayList4 = arrayList3;
                                int i5 = i3;
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= i5) {
                                        arrayList = arrayList4;
                                        arrayList.add(fArr);
                                        break;
                                    }
                                    float f = fArr[i6];
                                    if (Float.isNaN(f) || Float.isInfinite(f)) {
                                        arrayList = arrayList4;
                                    } else {
                                        i6++;
                                    }
                                }
                            } else {
                                jSONArray2 = jSONArrayOptJSONArray;
                                arrayList = arrayList3;
                            }
                            z = true;
                            break;
                        } else {
                            jSONArray2 = jSONArrayOptJSONArray;
                            arrayList = arrayList3;
                        }
                        i2++;
                        arrayList3 = arrayList;
                        jSONArrayOptJSONArray = jSONArray2;
                    }
                    jSONArray = jSONArrayOptJSONArray;
                    ArrayList arrayList5 = arrayList3;
                    if (arrayList5.size() > 8) {
                        z = true;
                    }
                    String strOptString2 = jSONObjectOptJSONObject.optString("role");
                    if (AbstractC8011tn2.o(strOptString2)) {
                        strOptString2 = "family";
                    }
                    arrayList2.add(new C1404Nm2(str2, strJ, strOptString2, jSONObjectOptJSONObject.optString("model"), jSONObjectOptJSONObject.optLong("created_at"), AbstractC6552oM.l0(arrayList5, 8), jSONObjectOptJSONObject.optString("contact_name"), jSONObjectOptJSONObject.optString("phone")));
                }
            }
            i++;
            jSONArrayOptJSONArray = jSONArray;
        }
        return new C0007Ab0(arrayList2, z);
    }

    /* JADX WARN: Code duplicated, block: B:68:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    public static C1849Ru k(String str) {
        int i;
        char cCharAt;
        byte[] bArr = AbstractC2705a.a;
        int length = str.length();
        while (length > 0 && ((cCharAt = str.charAt(length - 1)) == '=' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == ' ' || cCharAt == '\t')) {
            length--;
        }
        int i2 = (int) ((((long) length) * 6) / 8);
        byte[] bArrCopyOf = new byte[i2];
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (i3 >= length) {
                int i7 = i4 % 4;
                if (i7 != 1) {
                    if (i7 == 2) {
                        bArrCopyOf[i6] = (byte) ((i5 << 12) >> 16);
                        i6 = 1 + i6;
                    } else if (i7 == 3) {
                        int i8 = i5 << 6;
                        int i9 = 1 + i6;
                        bArrCopyOf[i6] = (byte) (i8 >> 16);
                        i6 += 2;
                        bArrCopyOf[i9] = (byte) (i8 >> 8);
                    }
                    if (i6 != i2) {
                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, i6);
                    }
                }
                if (bArrCopyOf != null) {
                    return new C1849Ru(bArrCopyOf);
                }
                return null;
            }
            char cCharAt2 = str.charAt(i3);
            if ('A' <= cCharAt2 && cCharAt2 < '[') {
                i = cCharAt2 - 'A';
            } else if ('a' <= cCharAt2 && cCharAt2 < '{') {
                i = cCharAt2 - 'G';
            } else if ('0' <= cCharAt2 && cCharAt2 < ':') {
                i = cCharAt2 + 4;
            } else if (cCharAt2 == '+' || cCharAt2 == '-') {
                i = 62;
            } else {
                if (cCharAt2 != '/' && cCharAt2 != '_') {
                    if (cCharAt2 != '\n' && cCharAt2 != '\r' && cCharAt2 != ' ' && cCharAt2 != '\t') {
                        break;
                    }
                } else {
                    i = 63;
                }
                i3++;
            }
            int i10 = i | (i5 << 6);
            i4++;
            if (i4 % 4 == 0) {
                bArrCopyOf[i6] = (byte) (i10 >> 16);
                int i11 = i6 + 2;
                bArrCopyOf[i6 + 1] = (byte) (i10 >> 8);
                i6 += 3;
                bArrCopyOf[i11] = (byte) i10;
            }
            i5 = i10;
            i3++;
        }
        bArrCopyOf = null;
        if (bArrCopyOf != null) {
            return new C1849Ru(bArrCopyOf);
        }
        return null;
    }

    public static C1849Ru l(String str) {
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: ".concat(str).toString());
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (AbstractC0834Ia.a(str.charAt(i2 + 1)) + (AbstractC0834Ia.a(str.charAt(i2)) << 4));
        }
        return new C1849Ru(bArr);
    }

    public static C1849Ru m(String str) {
        C1849Ru c1849Ru = new C1849Ru(str.getBytes(SD.a));
        c1849Ru.Q = str;
        return c1849Ru;
    }

    public static void n(Context context, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, int i) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            interfaceC0035Ai0 = C0683Go0.X;
        }
        if (HunterSttNative.INSTANCE.getAvailable()) {
            Context applicationContext = context.getApplicationContext();
            new Thread(new RunnableC3256c3(applicationContext, 2), "hstt-retire").start();
            C0083Au0.o.d(applicationContext, z, new C8101u8(applicationContext, interfaceC0035Ai0, 2));
        }
    }

    public static File o(Context context, String str) {
        File file = new File(context.getExternalFilesDir(null), AbstractC6079mb1.e("code/", str, "/.maya"));
        file.mkdirs();
        return new File(file, "chat.json");
    }

    public static EnumC3991en p(String str) {
        Object next;
        C5954m70 c5954m70 = EnumC3991en.K0;
        C2974b0 c2974b0K = AbstractC0707Gu0.k(c5954m70, c5954m70);
        while (c2974b0K.hasNext()) {
            next = c2974b0K.next();
            if (AbstractC2894ag3.b(((EnumC3991en) next).O, str)) {
                return (EnumC3991en) next;
            }
        }
        next = null;
        return (EnumC3991en) next;
    }

    public static EnumC0627Ga0 q(String str) {
        Object next;
        C5954m70 c5954m70 = EnumC0627Ga0.V;
        C2974b0 c2974b0K = AbstractC0707Gu0.k(c5954m70, c5954m70);
        do {
            if (!c2974b0K.hasNext()) {
                next = null;
                break;
            }
            next = c2974b0K.next();
        } while (!AbstractC2894ag3.b(((EnumC0627Ga0) next).O, str));
        EnumC0627Ga0 enumC0627Ga0 = (EnumC0627Ga0) next;
        return enumC0627Ga0 == null ? EnumC0627Ga0.S : enumC0627Ga0;
    }

    public static InterfaceC1002Jq r(C0794Hq c0794Hq) {
        List list = C5037ih0.a;
        EnumC4770hh0 enumC4770hh0B = C5037ih0.b(new C4502gh0(c0794Hq.c, c0794Hq.d, null, null, null, c0794Hq.e, 476));
        if (enumC4770hh0B != null) {
            return new C0898Iq(enumC4770hh0B);
        }
        int i = c0794Hq.a;
        int i2 = i & 4080;
        int i3 = i & 15;
        return (i3 == 1 ? i2 == 128 || i2 == 144 || i2 == 224 : i3 == 2 && i2 == 16) ? C8289uq0.d0 : C1799Rh1.Q;
    }

    public static C7246qx0 s(String str, byte[] bArr) {
        Object next;
        String str2;
        String str3;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        } catch (Throwable unused) {
        }
        int i = options.outWidth;
        int i2 = i < 0 ? 0 : i;
        int i3 = options.outHeight;
        int i4 = i3 < 0 ? 0 : i3;
        List list = AbstractC1938Sq0.a;
        String string = AbstractC5868ln2.s0(str).toString();
        Iterator it = AbstractC1938Sq0.a.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC8011tn2.u(string.toLowerCase(Locale.ROOT), (String) next, false));
        String str4 = (String) next;
        String string2 = AbstractC5868ln2.s0((str4 != null ? string.substring(str4.length()) : string).replace('_', ' ')).toString();
        String string3 = string2.length() == 0 ? AbstractC5868ln2.s0(string.replace('_', ' ')).toString() : string2;
        if (i2 <= 0 || i4 <= 0) {
            str2 = "";
        } else {
            str2 = i2 + "x" + i4;
        }
        String str5 = str2;
        List list2 = AbstractC1938Sq0.a;
        String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
        if (AbstractC8011tn2.u(lowerCase, "quote_", false) || AbstractC8011tn2.u(lowerCase, "story", false) || AbstractC8011tn2.u(lowerCase, "daily_quote", false)) {
            str3 = "poster";
        } else {
            str3 = AbstractC8011tn2.u(lowerCase, "edit_", false) ? "edit" : "other";
        }
        return new C7246qx0(i2, i4, string3, str5, str3);
    }

    public static ArrayList w(String str) {
        List listS = AbstractC5868ln2.S(str);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listS, 10));
        Iterator it = listS.iterator();
        while (it.hasNext()) {
            AbstractC0094Ax.w((String) it.next(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x015d  */
    /* JADX WARN: Code duplicated, block: B:156:0x021c  */
    /* JADX WARN: Code duplicated, block: B:193:0x028e  */
    /* JADX WARN: Code duplicated, block: B:97:0x014d  */
    public static InterfaceC1573Pd x(Context context, String str) {
        Object nu1;
        int i;
        Object nu2;
        Object nu3;
        Object nu4;
        Object nu5;
        String str2;
        int i2;
        Object nu6;
        int i3;
        boolean z;
        InterfaceC1573Pd c1365Nd;
        String strConcat;
        String str3;
        String str4;
        boolean z2;
        int i4;
        String strName;
        Context applicationContext = context.getApplicationContext();
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("maya_announce_voice_auto", 0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            nu1 = WM0.w.v(applicationContext).u();
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        GB2 gb2 = (GB2) nu1;
        String lowerCase = (gb2 == null || (strName = gb2.name()) == null) ? "unknown" : strName.toLowerCase(Locale.ROOT);
        EnumC3872eL1 enumC3872eL1 = EnumC3872eL1.T;
        if (gb2 == null) {
            i = 1;
        } else {
            Set set = CC2.a;
            i = !CC2.a(gb2, enumC3872eL1) ? 2 : 0;
        }
        if (i != 0) {
            R(sharedPreferences, i, jCurrentTimeMillis, str, "tier=".concat(lowerCase));
            return new C1365Nd(i);
        }
        try {
            Object obj = BG2.a;
            nu2 = BG2.c(applicationContext);
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        Object obj2 = EnumC8942xG2.HINGLISH;
        if (nu2 instanceof NU1) {
            nu2 = obj2;
        }
        EnumC8942xG2 enumC8942xG2 = (EnumC8942xG2) nu2;
        try {
            nu3 = Boolean.valueOf(!(AbstractC3553d83.h(applicationContext) instanceof C3478cs1));
        } catch (Throwable th3) {
            nu3 = new NU1(th3);
        }
        Object obj3 = Boolean.FALSE;
        if (nu3 instanceof NU1) {
            nu3 = obj3;
        }
        boolean zBooleanValue = ((Boolean) nu3).booleanValue();
        try {
            nu4 = C2363Ws1.a.o(applicationContext);
        } catch (Throwable th4) {
            nu4 = new NU1(th4);
        }
        if (nu4 instanceof NU1) {
            nu4 = null;
        }
        InterfaceC1635Ps1 interfaceC1635Ps1 = (InterfaceC1635Ps1) nu4;
        if (interfaceC1635Ps1 == null) {
            R(sharedPreferences, 8, jCurrentTimeMillis, str, "tier=".concat(lowerCase));
            return new C1365Nd(8);
        }
        C2363Ws1 c2363Ws1 = C2363Ws1.a;
        String str5 = C2363Ws1.d >= 0 ? C2363Ws1.g().a : "-";
        try {
            C7833t8 c7833t8 = C7833t8.a;
            nu5 = C7833t8.d.a(ZO2.a.a);
        } catch (Throwable th5) {
            nu5 = new NU1(th5);
        }
        Object obj4 = EnumC0616Fx1.S;
        if (nu5 instanceof NU1) {
            nu5 = obj4;
        }
        EnumC0616Fx1 enumC0616Fx1 = (EnumC0616Fx1) nu5;
        try {
            Object systemService = applicationContext.getApplicationContext().getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager == null) {
                str2 = "unknown";
                i4 = 5;
            } else {
                Network activeNetwork = connectivityManager.getActiveNetwork();
                NetworkCapabilities networkCapabilities = activeNetwork != null ? connectivityManager.getNetworkCapabilities(activeNetwork) : null;
                boolean zIsActiveNetworkMetered = connectivityManager.isActiveNetworkMetered();
                boolean z3 = networkCapabilities != null;
                if (networkCapabilities != null) {
                    str2 = "unknown";
                    try {
                        boolean z4 = networkCapabilities.hasCapability(12);
                        if (zIsActiveNetworkMetered || connectivityManager.getRestrictBackgroundStatus() != 3) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (z3 || !z4) {
                            i4 = 4;
                        } else if (zIsActiveNetworkMetered) {
                            i4 = z2 ? 3 : 2;
                        } else {
                            i4 = 1;
                        }
                    } catch (Exception unused) {
                        i2 = 5;
                    }
                } else {
                    str2 = "unknown";
                }
                if (zIsActiveNetworkMetered) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (z3) {
                    i4 = 4;
                } else {
                    i4 = 4;
                }
            }
            i2 = i4;
        } catch (Exception unused2) {
            str2 = "unknown";
        }
        try {
            EnumC5004ia1 enumC5004ia1 = (EnumC5004ia1) MayaForegroundService.i6.O.getValue();
            nu6 = Boolean.valueOf((enumC5004ia1 == EnumC5004ia1.O || enumC5004ia1 == EnumC5004ia1.S) ? false : true);
        } catch (Throwable th6) {
            nu6 = new NU1(th6);
        }
        Object obj5 = Boolean.FALSE;
        if (nu6 instanceof NU1) {
            nu6 = obj5;
        }
        boolean zBooleanValue2 = ((Boolean) nu6).booleanValue();
        String str6 = str5;
        boolean z5 = !AbstractC2894ag3.b(str6, "-");
        int i5 = i2;
        long j = sharedPreferences.getLong("last_try_ms", 0L);
        if (gb2 == null) {
            i3 = 1;
        } else {
            Set set2 = CC2.a;
            i3 = !CC2.a(gb2, enumC3872eL1) ? 2 : 0;
        }
        C1469Od c1469Od = C1469Od.a;
        C1323Ms1 c1323Ms1 = C1323Ms1.a;
        if (i3 != 0) {
            c1365Nd = new C1365Nd(i3);
        } else if (interfaceC1635Ps1 instanceof C1427Ns1) {
            c1365Nd = new C1365Nd(3);
        } else if (interfaceC1635Ps1 instanceof C1116Ks1) {
            c1365Nd = new C1365Nd(4);
        } else if (interfaceC1635Ps1 instanceof C1531Os1) {
            c1365Nd = new C1365Nd(5);
        } else {
            if (!(interfaceC1635Ps1.equals(c1323Ms1) ? true : interfaceC1635Ps1 instanceof C1219Ls1)) {
                boolean z6 = interfaceC1635Ps1 instanceof C1012Js1;
            }
            if (zBooleanValue) {
                if (!z5 || gb2 == null) {
                    z = false;
                } else {
                    Set set3 = CC2.a;
                    if (CC2.a(gb2, EnumC3872eL1.S)) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if ((enumC8942xG2 == EnumC8942xG2.HINGLISH || enumC8942xG2 == EnumC8942xG2.HINDI || enumC8942xG2 == EnumC8942xG2.ENGLISH) || z) {
                    int iOrdinal = enumC0616Fx1.ordinal();
                    if (iOrdinal == 1) {
                        c1365Nd = new C1365Nd(9);
                    } else if (iOrdinal == 2) {
                        c1365Nd = new C1365Nd(10);
                    } else if (jCurrentTimeMillis - j < 43200000) {
                        c1365Nd = new C1365Nd(11);
                    } else {
                        int iC = AbstractC0094Ax.C(i5);
                        if (iC == 0) {
                            c1365Nd = c1469Od;
                        } else if (iC != 1) {
                            if (iC == 2) {
                                c1365Nd = new C1365Nd(14);
                            } else if (iC == 3) {
                                c1365Nd = new C1365Nd(12);
                            } else {
                                if (iC != 4) {
                                    throw new C6288nN();
                                }
                                c1365Nd = new C1365Nd(13);
                            }
                        } else if (zBooleanValue2) {
                            c1365Nd = new C1365Nd(15);
                        } else {
                            c1365Nd = c1469Od;
                        }
                    }
                } else {
                    c1365Nd = new C1365Nd(7);
                }
            } else {
                c1365Nd = new C1365Nd(6);
            }
        }
        String strName2 = enumC8942xG2.name();
        Locale locale = Locale.ROOT;
        String lowerCase2 = strName2.toLowerCase(locale);
        if (interfaceC1635Ps1.equals(c1323Ms1)) {
            strConcat = "not_downloaded";
        } else if (interfaceC1635Ps1 instanceof C1116Ks1) {
            strConcat = "downloading";
        } else if (interfaceC1635Ps1 instanceof C1531Os1) {
            strConcat = "waiting_for_wifi";
        } else if (interfaceC1635Ps1 instanceof C1427Ns1) {
            strConcat = "ready";
        } else if (interfaceC1635Ps1 instanceof C1012Js1) {
            int i6 = ((C1012Js1) interfaceC1635Ps1).a;
            if (i6 == 1) {
                str3 = "INCOMPLETE";
            } else {
                if (i6 != 2) {
                    throw null;
                }
                str3 = "DAMAGED";
            }
            strConcat = "broken_".concat(str3.toLowerCase(locale));
        } else {
            if (!(interfaceC1635Ps1 instanceof C1219Ls1)) {
                throw new C6288nN();
            }
            strConcat = "failed_".concat(AbstractC7055qD2.p(((C1219Ls1) interfaceC1635Ps1).a).toLowerCase(locale));
        }
        if (i5 == 1) {
            str4 = "unmetered";
        } else if (i5 == 2) {
            str4 = "metered";
        } else if (i5 == 3) {
            str4 = "data_saver";
        } else if (i5 == 4) {
            str4 = "none";
        } else {
            if (i5 != 5) {
                throw null;
            }
            str4 = str2;
        }
        String lowerCase3 = enumC0616Fx1.name().toLowerCase(locale);
        String str7 = zBooleanValue2 ? " session=1" : "";
        StringBuilder sbN = AbstractC0094Ax.n("tier=", lowerCase, " ui=", lowerCase2, " pack=");
        AbstractC0707Gu0.p(sbN, strConcat, " net=", str4, " held=");
        String strJ = AbstractC1329Mu.j(sbN, str6, " key=", lowerCase3, str7);
        if (c1365Nd instanceof C1365Nd) {
            R(sharedPreferences, ((C1365Nd) c1365Nd).a, jCurrentTimeMillis, str, strJ);
        } else if (c1365Nd.equals(c1469Od)) {
            sharedPreferences.edit().putLong("last_try_ms", jCurrentTimeMillis).apply();
            try {
                AbstractC3806e6.c(AbstractC1329Mu.i(str, "): ", strJ, new StringBuilder("TTS-LOCAL announce auto-download (")));
            } catch (Throwable unused3) {
            }
            C2363Ws1.a.d(applicationContext);
        }
        return c1365Nd;
    }

    public static void z(String str) {
        R = Math.max(R, System.currentTimeMillis() + 90000);
        try {
            InterfaceC0139Bi0 interfaceC0139Bi0 = S;
            if (interfaceC0139Bi0 != null) {
                interfaceC0139Bi0.k(str);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0094 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:61:0x01e8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:62:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:65:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:66:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:67:0x01f9 A[PHI: r2 r5 r10
  0x01f9: PHI (r2v11 boolean) = (r2v10 boolean), (r2v18 boolean) binds: [B:58:0x01d6, B:66:0x01f7] A[DONT_GENERATE, DONT_INLINE]
  0x01f9: PHI (r5v12 Ke) = (r5v11 Ke), (r5v14 Ke) binds: [B:58:0x01d6, B:66:0x01f7] A[DONT_GENERATE, DONT_INLINE]
  0x01f9: PHI (r10v2 boolean) = (r10v1 boolean), (r10v4 boolean) binds: [B:58:0x01d6, B:66:0x01f7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public Object E(Context context, C1058Ke c1058Ke, File file, boolean z, InterfaceC4174fU interfaceC4174fU) {
        C7372rQ0 c7372rQ0;
        Object nu1;
        C7191qj1 c7191qj1;
        C1058Ke c1058Ke2;
        C7191qj1 c7191qj2;
        boolean zBooleanValue;
        C1058Ke c1058Ke3;
        boolean z2;
        C1058Ke c1058Ke4;
        boolean z3 = z;
        if (interfaceC4174fU instanceof C7372rQ0) {
            c7372rQ0 = (C7372rQ0) interfaceC4174fU;
            int i = c7372rQ0.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7372rQ0.X = i - Integer.MIN_VALUE;
            } else {
                c7372rQ0 = new C7372rQ0(this, interfaceC4174fU);
            }
        } else {
            c7372rQ0 = new C7372rQ0(this, interfaceC4174fU);
        }
        Object objH = c7372rQ0.V;
        XU xu = XU.O;
        int i2 = c7372rQ0.X;
        boolean z4 = false;
        if (i2 != 0) {
            if (i2 == 1) {
                c7191qj2 = c7372rQ0.R;
                Gg3.i(objH);
                c7372rQ0.R = null;
                c7372rQ0.X = 2;
                objH = c7191qj2.h(c7372rQ0);
                if (objH == xu) {
                    return xu;
                }
            } else if (i2 != 2) {
                if (i2 == 3) {
                    boolean z5 = c7372rQ0.T;
                    c1058Ke2 = c7372rQ0.S;
                    c7191qj1 = c7372rQ0.R;
                    Gg3.i(objH);
                    z3 = z5;
                    zBooleanValue = ((Boolean) objH).booleanValue();
                    if (zBooleanValue) {
                        c7372rQ0.R = c7191qj1;
                        c7372rQ0.S = c1058Ke2;
                        c7372rQ0.T = z3;
                        c7372rQ0.U = zBooleanValue;
                        c7372rQ0.X = 4;
                        objH = c7191qj1.h(c7372rQ0);
                        if (objH == xu) {
                            return xu;
                        }
                        c1058Ke3 = c1058Ke2;
                        z2 = z3;
                    } else {
                        c1058Ke4 = c1058Ke2;
                    }
                } else {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    zBooleanValue = c7372rQ0.U;
                    z2 = c7372rQ0.T;
                    c1058Ke3 = c7372rQ0.S;
                    Gg3.i(objH);
                }
                if (((Boolean) objH).booleanValue()) {
                    c1058Ke4 = c1058Ke3;
                    z3 = z2;
                    z4 = true;
                } else {
                    c1058Ke2 = c1058Ke3;
                    z3 = z2;
                    c1058Ke4 = c1058Ke2;
                }
            } else {
                Gg3.i(objH);
            }
            boolean zBooleanValue2 = ((Boolean) objH).booleanValue();
            File file2 = AbstractC3806e6.a;
            AbstractC3806e6.c("APK install: permission screen opened=" + zBooleanValue2);
            return new C3356cQ0(zBooleanValue2);
        }
        Gg3.i(objH);
        C7324rE0 c7324rE0 = MainActivity.n0;
        boolean z6 = MainActivity.o0;
        if (!context.getPackageManager().canRequestPackageInstalls() && z6) {
            AX ax = AbstractC5651l00.a;
            C6946pp0 c6946pp0 = AbstractC8996xU0.a;
            C7640sQ0 c7640sQ0 = new C7640sQ0(context, null);
            c7372rQ0.R = this;
            c7372rQ0.X = 1;
            if (AbstractC5030if3.h(c6946pp0, c7640sQ0, c7372rQ0) == xu) {
                return xu;
            }
            c7191qj2 = this;
            c7372rQ0.R = null;
            c7372rQ0.X = 2;
            objH = c7191qj2.h(c7372rQ0);
            if (objH == xu) {
                return xu;
            }
            boolean zBooleanValue3 = ((Boolean) objH).booleanValue();
            File file3 = AbstractC3806e6.a;
            AbstractC3806e6.c("APK install: permission screen opened=" + zBooleanValue3);
            return new C3356cQ0(zBooleanValue3);
        }
        try {
            nu1 = FileProvider.d(context, context.getPackageName() + ".fileprovider", file);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Throwable thA = OU1.a(nu1);
        if (thA != null) {
            File file4 = AbstractC3806e6.a;
            AbstractC3806e6.c("APK install: no content uri (" + thA.getClass().getSimpleName() + ")");
            return new C5497kQ0(c1058Ke.a, 5);
        }
        Uri uri = (Uri) nu1;
        if (!z6) {
            if (!AbstractC2347Wo1.a(new C2555Yo1(context).a)) {
                File file5 = AbstractC3806e6.a;
                AbstractC3806e6.c("APK install: " + c1058Ke.b + " not offered (app behind, notifications off)");
                return new ZP0(c1058Ke);
            }
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            try {
                NotificationChannel notificationChannel = new NotificationChannel("maya_apk_install", AbstractC8765wc3.h(context, R.string.toolsui_term_channel, new Object[0]), 4);
                notificationChannel.setSound(null, null);
                notificationManager.createNotificationChannel(notificationChannel);
            } catch (Throwable unused) {
            }
            PendingIntent activity = PendingIntent.getActivity(context, 7363, Ra3.b(context, uri).addFlags(268435456), 201326592);
            C0892Io1 c0892Io1 = new C0892Io1(context, "maya_apk_install");
            c0892Io1.B.icon = R.drawable.ic_stat_maya;
            c0892Io1.e = C0892Io1.c(AbstractC8765wc3.h(context, R.string.toolsui_term_get_install, new Object[0]));
            c0892Io1.f = C0892Io1.c(AbstractC8765wc3.h(context, R.string.toolsui_apk_ready, c1058Ke.d));
            c0892Io1.d(16, true);
            c0892Io1.g = activity;
            try {
                notificationManager.notify(7363, c0892Io1.b());
            } catch (Throwable unused2) {
            }
            c0 = new C1577Pe(c1058Ke, System.currentTimeMillis(), true, 4);
            File file6 = AbstractC3806e6.a;
            AbstractC3806e6.c("APK install: " + c1058Ke.b + " offered as a notification (app not in front)");
            return context.getPackageManager().canRequestPackageInstalls() ? new C4427gQ0(c1058Ke, z3) : new C3356cQ0(false);
        }
        AX ax2 = AbstractC5651l00.a;
        C6946pp0 c6946pp1 = AbstractC8996xU0.a;
        C7908tQ0 c7908tQ0 = new C7908tQ0(context, uri, null);
        c7372rQ0.R = this;
        c7372rQ0.S = c1058Ke;
        c7372rQ0.T = z3;
        c7372rQ0.X = 3;
        objH = AbstractC5030if3.h(c6946pp1, c7908tQ0, c7372rQ0);
        if (objH == xu) {
            return xu;
        }
        c7191qj1 = this;
        c1058Ke2 = c1058Ke;
        zBooleanValue = ((Boolean) objH).booleanValue();
        if (zBooleanValue) {
            c7372rQ0.R = c7191qj1;
            c7372rQ0.S = c1058Ke2;
            c7372rQ0.T = z3;
            c7372rQ0.U = zBooleanValue;
            c7372rQ0.X = 4;
            objH = c7191qj1.h(c7372rQ0);
            if (objH == xu) {
                return xu;
            }
            c1058Ke3 = c1058Ke2;
            z2 = z3;
            if (((Boolean) objH).booleanValue()) {
                c1058Ke4 = c1058Ke3;
                z3 = z2;
                z4 = true;
            } else {
                c1058Ke2 = c1058Ke3;
                z3 = z2;
                c1058Ke4 = c1058Ke2;
            }
        } else {
            c1058Ke4 = c1058Ke2;
        }
        File file7 = AbstractC3806e6.a;
        StringBuilder sbM = AbstractC0094Ax.m("APK install: ", c1058Ke4.b, " v", c1058Ke4.c);
        sbM.append(" installer launched=");
        sbM.append(zBooleanValue);
        sbM.append(" seen=");
        sbM.append(z4);
        AbstractC3806e6.c(sbM.toString());
        if (!z4) {
            return new C4159fQ0(c1058Ke4);
        }
        c0 = new C1577Pe(c1058Ke4, System.currentTimeMillis(), false, 12);
        return new C4695hQ0(c1058Ke4, z3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [NU1] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v6 */
    public synchronized List K(Context context, String str) {
        ?? nu1;
        try {
            File fileO = o(context, str);
            if (!fileO.exists()) {
                return Q50.O;
            }
            try {
                JSONArray jSONArray = new JSONArray(AbstractC3946ed0.m(fileO));
                ZB0 zb0O = AbstractC9316yf3.o(0, jSONArray.length());
                nu1 = new ArrayList();
                YB0 it = zb0O.iterator();
                while (it.Q) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(it.a());
                    C3060bJ c3060bJ = null;
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString = jSONObjectOptJSONObject.optString("text");
                        if (!AbstractC8011tn2.o(strOptString)) {
                            long jOptLong = jSONObjectOptJSONObject.optLong("at");
                            boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("user");
                            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("attached");
                            ZB0 zb0O2 = AbstractC9316yf3.o(0, jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.length() : 0);
                            ArrayList arrayList = new ArrayList();
                            YB0 it2 = zb0O2.iterator();
                            while (it2.Q) {
                                String strOptString2 = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.optString(it2.a()) : null;
                                if (strOptString2 != null) {
                                    arrayList.add(strOptString2);
                                }
                            }
                            c3060bJ = new C3060bJ(jOptLong, zOptBoolean, strOptString, arrayList);
                        }
                    }
                    if (c3060bJ != null) {
                        nu1.add(c3060bJ);
                    }
                }
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Q50 q50 = Q50.O;
            boolean z = nu1 instanceof NU1;
            ?? r1 = nu1;
            if (z) {
                r1 = q50;
            }
            return (List) r1;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object N(InterfaceC4174fU interfaceC4174fU, Context context, String str) {
        RJ1 rj1;
        String str2;
        if (interfaceC4174fU instanceof RJ1) {
            rj1 = (RJ1) interfaceC4174fU;
            int i = rj1.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                rj1.U = i - Integer.MIN_VALUE;
            } else {
                rj1 = new RJ1(this, interfaceC4174fU);
            }
        } else {
            rj1 = new RJ1(this, interfaceC4174fU);
        }
        Object objC = rj1.S;
        XU xu = XU.O;
        int i2 = rj1.U;
        if (i2 == 0) {
            Gg3.i(objC);
            String string = AbstractC5868ln2.s0(str).toString();
            if (!AbstractC8011tn2.o(string)) {
                return string;
            }
            Rg3 rg3 = Rg3.R;
            rj1.R = context;
            rj1.U = 1;
            objC = rg3.C(rj1, context, false);
            if (objC == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            context = rj1.R;
            Gg3.i(objC);
        }
        C5625ku c5625ku = (C5625ku) objC;
        if (c5625ku != null && (str2 = c5625ku.k) != null) {
            if (!(!AbstractC8011tn2.o(str2))) {
                str2 = null;
            }
            if (str2 != null) {
                return str2;
            }
        }
        String string2 = C2528Yh2.b.m(context).a.getString("handle", "");
        return string2 != null ? string2 : "";
    }

    /* JADX WARN: Code duplicated, block: B:61:0x012d  */
    /* JADX WARN: Code duplicated, block: B:63:0x0149 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x014a A[PHI: r0
  0x014a: PHI (r0v43 java.lang.Object) = (r0v39 java.lang.Object), (r0v1 java.lang.Object) binds: [B:62:0x0147, B:18:0x0050] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x014b  */
    /* JADX WARN: Code duplicated, block: B:67:0x014f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0184 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x0185 A[PHI: r0
  0x0185: PHI (r0v44 java.lang.Object) = (r0v37 java.lang.Object), (r0v1 java.lang.Object) binds: [B:68:0x0182, B:17:0x004b] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x0186  */
    /* JADX WARN: Code duplicated, block: B:73:0x018a  */
    /* JADX WARN: Code duplicated, block: B:75:0x0196  */
    /* JADX WARN: Code duplicated, block: B:77:0x019d  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:83:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:85:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:88:0x01d8  */
    public Object P(C5592kl2 c5592kl2, long j, InterfaceC0659Gi0 interfaceC0659Gi0, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0659Gi0 interfaceC0659Gi1, InterfaceC0035Ai0 interfaceC0035Ai1, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC4174fU interfaceC4174fU) {
        C5057il2 c5057il2;
        long jLongValue;
        InterfaceC0035Ai0 interfaceC0035Ai2;
        InterfaceC0555Fi0 interfaceC0555Fi1;
        InterfaceC0659Gi0 interfaceC0659Gi2;
        InterfaceC0035Ai0 interfaceC0035Ai3;
        InterfaceC0139Bi0 interfaceC0139Bi1;
        C5592kl2 c5592kl3;
        InterfaceC0035Ai0 interfaceC0035Ai4;
        InterfaceC0035Ai0 interfaceC0035Ai5;
        InterfaceC0659Gi0 interfaceC0659Gi3;
        InterfaceC0555Fi0 interfaceC0555Fi2;
        long j2;
        long j3;
        InterfaceC0139Bi0 interfaceC0139Bi2;
        InterfaceC1215Lr1 c1112Kr1;
        C5592kl2 c5592kl4;
        InterfaceC0659Gi0 interfaceC0659Gi4;
        InterfaceC0139Bi0 interfaceC0139Bi3;
        boolean z;
        C5592kl2 c5592kl5 = c5592kl2;
        long j4 = j;
        if (interfaceC4174fU instanceof C5057il2) {
            c5057il2 = (C5057il2) interfaceC4174fU;
            int i = c5057il2.b0;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5057il2.b0 = i - Integer.MIN_VALUE;
            } else {
                c5057il2 = new C5057il2(this, interfaceC4174fU);
            }
        } else {
            c5057il2 = new C5057il2(this, interfaceC4174fU);
        }
        Object objI = c5057il2.Z;
        Object obj = XU.O;
        int i2 = c5057il2.b0;
        try {
            if (i2 == 0) {
                Gg3.i(objI);
                jLongValue = ((Number) interfaceC0035Ai1.a()).longValue();
                try {
                    Object l = new Long(j4);
                    c5057il2.R = c5592kl5;
                    interfaceC0035Ai2 = interfaceC0035Ai0;
                    try {
                        c5057il2.S = interfaceC0035Ai2;
                        interfaceC0555Fi1 = interfaceC0555Fi0;
                        try {
                            c5057il2.T = interfaceC0555Fi1;
                            interfaceC0659Gi2 = interfaceC0659Gi1;
                            try {
                                c5057il2.U = interfaceC0659Gi2;
                                interfaceC0035Ai3 = interfaceC0035Ai1;
                                try {
                                    c5057il2.V = interfaceC0035Ai3;
                                    interfaceC0139Bi1 = interfaceC0139Bi0;
                                    try {
                                        c5057il2.W = interfaceC0139Bi1;
                                        c5057il2.X = j4;
                                        c5057il2.Y = jLongValue;
                                        c5057il2.b0 = 1;
                                        objI = interfaceC0659Gi0.i(c5592kl5, l, c5057il2);
                                        if (objI == obj) {
                                            return obj;
                                        }
                                        c5592kl3 = c5592kl5;
                                        interfaceC0035Ai4 = interfaceC0035Ai2;
                                        interfaceC0035Ai5 = interfaceC0035Ai3;
                                        interfaceC0659Gi3 = interfaceC0659Gi2;
                                        interfaceC0555Fi2 = interfaceC0555Fi1;
                                        j2 = j4;
                                        j3 = jLongValue;
                                        interfaceC0139Bi2 = interfaceC0139Bi1;
                                    } catch (Throwable th) {
                                        th = th;
                                        interfaceC0139Bi1.k("TTS hunter-ondevice threw " + th.getClass().getSimpleName() + " - the other voices take the line");
                                        C5592kl2 c5592kl6 = c5592kl5;
                                        c1112Kr1 = new C1112Kr1("threw");
                                        c5592kl4 = c5592kl6;
                                        InterfaceC0139Bi0 interfaceC0139Bi4 = interfaceC0139Bi1;
                                        interfaceC0555Fi2 = interfaceC0555Fi1;
                                        interfaceC0659Gi4 = interfaceC0659Gi2;
                                        j2 = j4;
                                        interfaceC0139Bi3 = interfaceC0139Bi4;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    interfaceC0139Bi1 = interfaceC0139Bi0;
                                    interfaceC0139Bi1.k("TTS hunter-ondevice threw " + th.getClass().getSimpleName() + " - the other voices take the line");
                                    C5592kl2 c5592kl7 = c5592kl5;
                                    c1112Kr1 = new C1112Kr1("threw");
                                    c5592kl4 = c5592kl7;
                                    InterfaceC0139Bi0 interfaceC0139Bi5 = interfaceC0139Bi1;
                                    interfaceC0555Fi2 = interfaceC0555Fi1;
                                    interfaceC0659Gi4 = interfaceC0659Gi2;
                                    j2 = j4;
                                    interfaceC0139Bi3 = interfaceC0139Bi5;
                                    if (AbstractC2894ag3.b(c1112Kr1, C1008Jr1.a)) {
                                        String str = c5592kl4.a;
                                        Long l2 = new Long(j2);
                                        c5057il2.R = null;
                                        c5057il2.S = null;
                                        c5057il2.T = null;
                                        c5057il2.U = null;
                                        c5057il2.V = null;
                                        c5057il2.W = null;
                                        c5057il2.b0 = 2;
                                        objI = interfaceC0659Gi4.i(str, l2, c5057il2);
                                        if (objI == obj) {
                                            return obj;
                                        }
                                        return objI;
                                    }
                                    if (c1112Kr1 instanceof C1112Kr1) {
                                        String str2 = c5592kl4.a;
                                        Long l3 = new Long(AbstractC9316yf3.j(j2 - (((Number) interfaceC0035Ai3.a()).longValue() - jLongValue), 0L, j2));
                                        c5057il2.R = null;
                                        c5057il2.S = null;
                                        c5057il2.T = null;
                                        c5057il2.U = null;
                                        c5057il2.V = null;
                                        c5057il2.W = null;
                                        c5057il2.b0 = 3;
                                        objI = interfaceC0659Gi4.i(str2, l3, c5057il2);
                                        if (objI == obj) {
                                            return obj;
                                        }
                                        return objI;
                                    }
                                    if (!(c1112Kr1 instanceof C0904Ir1)) {
                                        throw new C6288nN();
                                    }
                                    if (!((Boolean) interfaceC0035Ai2.a()).booleanValue()) {
                                        C3447ck2 c3447ck2 = ((C0904Ir1) c1112Kr1).a;
                                        c5057il2.R = interfaceC0139Bi3;
                                        c5057il2.S = c1112Kr1;
                                        c5057il2.T = null;
                                        c5057il2.U = null;
                                        c5057il2.V = null;
                                        c5057il2.W = null;
                                        c5057il2.b0 = 4;
                                        objI = interfaceC0555Fi2.j(c3447ck2, c5057il2);
                                        if (objI == obj) {
                                            return obj;
                                        }
                                        if (!((Boolean) objI).booleanValue()) {
                                            interfaceC0139Bi3.k("TTS hunter-ondevice made the line and could not play it - the caller's own voice says it");
                                            z = false;
                                        } else if (((C0904Ir1) c1112Kr1).b) {
                                            interfaceC0139Bi3.k("TTS cached (hunter-ondevice) - spoke in her own voice");
                                        }
                                        return Boolean.valueOf(z);
                                    }
                                    interfaceC0139Bi3.k("TTS hunter-ondevice made the line and did not play it - a live session has the speaker");
                                    z = true;
                                    return Boolean.valueOf(z);
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                interfaceC0035Ai3 = interfaceC0035Ai1;
                                interfaceC0139Bi1 = interfaceC0139Bi0;
                                interfaceC0139Bi1.k("TTS hunter-ondevice threw " + th.getClass().getSimpleName() + " - the other voices take the line");
                                C5592kl2 c5592kl8 = c5592kl5;
                                c1112Kr1 = new C1112Kr1("threw");
                                c5592kl4 = c5592kl8;
                                InterfaceC0139Bi0 interfaceC0139Bi6 = interfaceC0139Bi1;
                                interfaceC0555Fi2 = interfaceC0555Fi1;
                                interfaceC0659Gi4 = interfaceC0659Gi2;
                                j2 = j4;
                                interfaceC0139Bi3 = interfaceC0139Bi6;
                                if (AbstractC2894ag3.b(c1112Kr1, C1008Jr1.a)) {
                                    String str3 = c5592kl4.a;
                                    Long l4 = new Long(j2);
                                    c5057il2.R = null;
                                    c5057il2.S = null;
                                    c5057il2.T = null;
                                    c5057il2.U = null;
                                    c5057il2.V = null;
                                    c5057il2.W = null;
                                    c5057il2.b0 = 2;
                                    objI = interfaceC0659Gi4.i(str3, l4, c5057il2);
                                    if (objI == obj) {
                                        return obj;
                                    }
                                    return objI;
                                }
                                if (c1112Kr1 instanceof C1112Kr1) {
                                    String str4 = c5592kl4.a;
                                    Long l5 = new Long(AbstractC9316yf3.j(j2 - (((Number) interfaceC0035Ai3.a()).longValue() - jLongValue), 0L, j2));
                                    c5057il2.R = null;
                                    c5057il2.S = null;
                                    c5057il2.T = null;
                                    c5057il2.U = null;
                                    c5057il2.V = null;
                                    c5057il2.W = null;
                                    c5057il2.b0 = 3;
                                    objI = interfaceC0659Gi4.i(str4, l5, c5057il2);
                                    if (objI == obj) {
                                        return obj;
                                    }
                                    return objI;
                                }
                                if (!(c1112Kr1 instanceof C0904Ir1)) {
                                    throw new C6288nN();
                                }
                                if (!((Boolean) interfaceC0035Ai2.a()).booleanValue()) {
                                    C3447ck2 c3447ck3 = ((C0904Ir1) c1112Kr1).a;
                                    c5057il2.R = interfaceC0139Bi3;
                                    c5057il2.S = c1112Kr1;
                                    c5057il2.T = null;
                                    c5057il2.U = null;
                                    c5057il2.V = null;
                                    c5057il2.W = null;
                                    c5057il2.b0 = 4;
                                    objI = interfaceC0555Fi2.j(c3447ck3, c5057il2);
                                    if (objI == obj) {
                                        return obj;
                                    }
                                    if (!((Boolean) objI).booleanValue()) {
                                        interfaceC0139Bi3.k("TTS hunter-ondevice made the line and could not play it - the caller's own voice says it");
                                        z = false;
                                    } else if (((C0904Ir1) c1112Kr1).b) {
                                        interfaceC0139Bi3.k("TTS cached (hunter-ondevice) - spoke in her own voice");
                                    }
                                    return Boolean.valueOf(z);
                                }
                                interfaceC0139Bi3.k("TTS hunter-ondevice made the line and did not play it - a live session has the speaker");
                                z = true;
                                return Boolean.valueOf(z);
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            interfaceC0659Gi2 = interfaceC0659Gi1;
                            interfaceC0035Ai3 = interfaceC0035Ai1;
                            interfaceC0139Bi1 = interfaceC0139Bi0;
                            interfaceC0139Bi1.k("TTS hunter-ondevice threw " + th.getClass().getSimpleName() + " - the other voices take the line");
                            C5592kl2 c5592kl9 = c5592kl5;
                            c1112Kr1 = new C1112Kr1("threw");
                            c5592kl4 = c5592kl9;
                            InterfaceC0139Bi0 interfaceC0139Bi7 = interfaceC0139Bi1;
                            interfaceC0555Fi2 = interfaceC0555Fi1;
                            interfaceC0659Gi4 = interfaceC0659Gi2;
                            j2 = j4;
                            interfaceC0139Bi3 = interfaceC0139Bi7;
                            if (AbstractC2894ag3.b(c1112Kr1, C1008Jr1.a)) {
                                String str5 = c5592kl4.a;
                                Long l6 = new Long(j2);
                                c5057il2.R = null;
                                c5057il2.S = null;
                                c5057il2.T = null;
                                c5057il2.U = null;
                                c5057il2.V = null;
                                c5057il2.W = null;
                                c5057il2.b0 = 2;
                                objI = interfaceC0659Gi4.i(str5, l6, c5057il2);
                                if (objI == obj) {
                                    return obj;
                                }
                                return objI;
                            }
                            if (c1112Kr1 instanceof C1112Kr1) {
                                String str6 = c5592kl4.a;
                                Long l7 = new Long(AbstractC9316yf3.j(j2 - (((Number) interfaceC0035Ai3.a()).longValue() - jLongValue), 0L, j2));
                                c5057il2.R = null;
                                c5057il2.S = null;
                                c5057il2.T = null;
                                c5057il2.U = null;
                                c5057il2.V = null;
                                c5057il2.W = null;
                                c5057il2.b0 = 3;
                                objI = interfaceC0659Gi4.i(str6, l7, c5057il2);
                                if (objI == obj) {
                                    return obj;
                                }
                                return objI;
                            }
                            if (!(c1112Kr1 instanceof C0904Ir1)) {
                                throw new C6288nN();
                            }
                            if (!((Boolean) interfaceC0035Ai2.a()).booleanValue()) {
                                C3447ck2 c3447ck4 = ((C0904Ir1) c1112Kr1).a;
                                c5057il2.R = interfaceC0139Bi3;
                                c5057il2.S = c1112Kr1;
                                c5057il2.T = null;
                                c5057il2.U = null;
                                c5057il2.V = null;
                                c5057il2.W = null;
                                c5057il2.b0 = 4;
                                objI = interfaceC0555Fi2.j(c3447ck4, c5057il2);
                                if (objI == obj) {
                                    return obj;
                                }
                                if (!((Boolean) objI).booleanValue()) {
                                    interfaceC0139Bi3.k("TTS hunter-ondevice made the line and could not play it - the caller's own voice says it");
                                    z = false;
                                } else if (((C0904Ir1) c1112Kr1).b) {
                                    interfaceC0139Bi3.k("TTS cached (hunter-ondevice) - spoke in her own voice");
                                }
                                return Boolean.valueOf(z);
                            }
                            interfaceC0139Bi3.k("TTS hunter-ondevice made the line and did not play it - a live session has the speaker");
                            z = true;
                            return Boolean.valueOf(z);
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        interfaceC0555Fi1 = interfaceC0555Fi0;
                        interfaceC0659Gi2 = interfaceC0659Gi1;
                        interfaceC0035Ai3 = interfaceC0035Ai1;
                        interfaceC0139Bi1 = interfaceC0139Bi0;
                        interfaceC0139Bi1.k("TTS hunter-ondevice threw " + th.getClass().getSimpleName() + " - the other voices take the line");
                        C5592kl2 c5592kl10 = c5592kl5;
                        c1112Kr1 = new C1112Kr1("threw");
                        c5592kl4 = c5592kl10;
                        InterfaceC0139Bi0 interfaceC0139Bi8 = interfaceC0139Bi1;
                        interfaceC0555Fi2 = interfaceC0555Fi1;
                        interfaceC0659Gi4 = interfaceC0659Gi2;
                        j2 = j4;
                        interfaceC0139Bi3 = interfaceC0139Bi8;
                        if (AbstractC2894ag3.b(c1112Kr1, C1008Jr1.a)) {
                            String str7 = c5592kl4.a;
                            Long l8 = new Long(j2);
                            c5057il2.R = null;
                            c5057il2.S = null;
                            c5057il2.T = null;
                            c5057il2.U = null;
                            c5057il2.V = null;
                            c5057il2.W = null;
                            c5057il2.b0 = 2;
                            objI = interfaceC0659Gi4.i(str7, l8, c5057il2);
                            if (objI == obj) {
                                return obj;
                            }
                            return objI;
                        }
                        if (c1112Kr1 instanceof C1112Kr1) {
                            String str8 = c5592kl4.a;
                            Long l9 = new Long(AbstractC9316yf3.j(j2 - (((Number) interfaceC0035Ai3.a()).longValue() - jLongValue), 0L, j2));
                            c5057il2.R = null;
                            c5057il2.S = null;
                            c5057il2.T = null;
                            c5057il2.U = null;
                            c5057il2.V = null;
                            c5057il2.W = null;
                            c5057il2.b0 = 3;
                            objI = interfaceC0659Gi4.i(str8, l9, c5057il2);
                            if (objI == obj) {
                                return obj;
                            }
                            return objI;
                        }
                        if (!(c1112Kr1 instanceof C0904Ir1)) {
                            throw new C6288nN();
                        }
                        if (!((Boolean) interfaceC0035Ai2.a()).booleanValue()) {
                            C3447ck2 c3447ck5 = ((C0904Ir1) c1112Kr1).a;
                            c5057il2.R = interfaceC0139Bi3;
                            c5057il2.S = c1112Kr1;
                            c5057il2.T = null;
                            c5057il2.U = null;
                            c5057il2.V = null;
                            c5057il2.W = null;
                            c5057il2.b0 = 4;
                            objI = interfaceC0555Fi2.j(c3447ck5, c5057il2);
                            if (objI == obj) {
                                return obj;
                            }
                            if (!((Boolean) objI).booleanValue()) {
                                interfaceC0139Bi3.k("TTS hunter-ondevice made the line and could not play it - the caller's own voice says it");
                                z = false;
                            } else if (((C0904Ir1) c1112Kr1).b) {
                                interfaceC0139Bi3.k("TTS cached (hunter-ondevice) - spoke in her own voice");
                            }
                            return Boolean.valueOf(z);
                        }
                        interfaceC0139Bi3.k("TTS hunter-ondevice made the line and did not play it - a live session has the speaker");
                        z = true;
                        return Boolean.valueOf(z);
                    }
                } catch (Throwable th6) {
                    th = th6;
                    interfaceC0035Ai2 = interfaceC0035Ai0;
                }
            } else {
                if (i2 != 1) {
                    if (i2 == 2) {
                        Gg3.i(objI);
                        return objI;
                    }
                    if (i2 == 3) {
                        Gg3.i(objI);
                        return objI;
                    }
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c1112Kr1 = (InterfaceC1215Lr1) c5057il2.S;
                    interfaceC0139Bi3 = (InterfaceC0139Bi0) c5057il2.R;
                    Gg3.i(objI);
                    if (!((Boolean) objI).booleanValue()) {
                        interfaceC0139Bi3.k("TTS hunter-ondevice made the line and could not play it - the caller's own voice says it");
                        z = false;
                    } else {
                        if (((C0904Ir1) c1112Kr1).b) {
                            interfaceC0139Bi3.k("TTS cached (hunter-ondevice) - spoke in her own voice");
                        }
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
                j3 = c5057il2.Y;
                j2 = c5057il2.X;
                interfaceC0139Bi2 = c5057il2.W;
                interfaceC0035Ai5 = c5057il2.V;
                interfaceC0659Gi3 = c5057il2.U;
                interfaceC0555Fi2 = c5057il2.T;
                interfaceC0035Ai4 = (InterfaceC0035Ai0) c5057il2.S;
                c5592kl3 = (C5592kl2) c5057il2.R;
                try {
                    Gg3.i(objI);
                } catch (Throwable th7) {
                    th = th7;
                    InterfaceC0555Fi0 interfaceC0555Fi3 = interfaceC0555Fi2;
                    interfaceC0139Bi1 = interfaceC0139Bi2;
                    InterfaceC0659Gi0 interfaceC0659Gi5 = interfaceC0659Gi3;
                    interfaceC0035Ai3 = interfaceC0035Ai5;
                    C5592kl2 c5592kl11 = c5592kl3;
                    interfaceC0035Ai2 = interfaceC0035Ai4;
                    jLongValue = j3;
                    c5592kl5 = c5592kl11;
                    j4 = j2;
                    interfaceC0659Gi2 = interfaceC0659Gi5;
                    interfaceC0555Fi1 = interfaceC0555Fi3;
                    interfaceC0139Bi1.k("TTS hunter-ondevice threw " + th.getClass().getSimpleName() + " - the other voices take the line");
                    C5592kl2 c5592kl12 = c5592kl5;
                    c1112Kr1 = new C1112Kr1("threw");
                    c5592kl4 = c5592kl12;
                    InterfaceC0139Bi0 interfaceC0139Bi9 = interfaceC0139Bi1;
                    interfaceC0555Fi2 = interfaceC0555Fi1;
                    interfaceC0659Gi4 = interfaceC0659Gi2;
                    j2 = j4;
                    interfaceC0139Bi3 = interfaceC0139Bi9;
                }
            }
            long j5 = j3;
            c1112Kr1 = (InterfaceC1215Lr1) objI;
            interfaceC0139Bi3 = interfaceC0139Bi2;
            c5592kl4 = c5592kl3;
            interfaceC0659Gi4 = interfaceC0659Gi3;
            interfaceC0035Ai3 = interfaceC0035Ai5;
            interfaceC0035Ai2 = interfaceC0035Ai4;
            jLongValue = j5;
            if (AbstractC2894ag3.b(c1112Kr1, C1008Jr1.a)) {
                String str9 = c5592kl4.a;
                Long l10 = new Long(j2);
                c5057il2.R = null;
                c5057il2.S = null;
                c5057il2.T = null;
                c5057il2.U = null;
                c5057il2.V = null;
                c5057il2.W = null;
                c5057il2.b0 = 2;
                objI = interfaceC0659Gi4.i(str9, l10, c5057il2);
                if (objI == obj) {
                    return obj;
                }
                return objI;
            }
            if (c1112Kr1 instanceof C1112Kr1) {
                String str10 = c5592kl4.a;
                Long l11 = new Long(AbstractC9316yf3.j(j2 - (((Number) interfaceC0035Ai3.a()).longValue() - jLongValue), 0L, j2));
                c5057il2.R = null;
                c5057il2.S = null;
                c5057il2.T = null;
                c5057il2.U = null;
                c5057il2.V = null;
                c5057il2.W = null;
                c5057il2.b0 = 3;
                objI = interfaceC0659Gi4.i(str10, l11, c5057il2);
                if (objI == obj) {
                    return obj;
                }
                return objI;
            }
            if (!(c1112Kr1 instanceof C0904Ir1)) {
                throw new C6288nN();
            }
            if (!((Boolean) interfaceC0035Ai2.a()).booleanValue()) {
                C3447ck2 c3447ck6 = ((C0904Ir1) c1112Kr1).a;
                c5057il2.R = interfaceC0139Bi3;
                c5057il2.S = c1112Kr1;
                c5057il2.T = null;
                c5057il2.U = null;
                c5057il2.V = null;
                c5057il2.W = null;
                c5057il2.b0 = 4;
                objI = interfaceC0555Fi2.j(c3447ck6, c5057il2);
                if (objI == obj) {
                    return obj;
                }
                if (!((Boolean) objI).booleanValue()) {
                    interfaceC0139Bi3.k("TTS hunter-ondevice made the line and could not play it - the caller's own voice says it");
                    z = false;
                } else if (((C0904Ir1) c1112Kr1).b) {
                    interfaceC0139Bi3.k("TTS cached (hunter-ondevice) - spoke in her own voice");
                }
                return Boolean.valueOf(z);
            }
            interfaceC0139Bi3.k("TTS hunter-ondevice made the line and did not play it - a live session has the speaker");
            z = true;
            return Boolean.valueOf(z);
        } catch (CancellationException e) {
            throw e;
        }
    }

    public synchronized void S(Context context, String str, C3060bJ c3060bJ) {
        List<C3060bJ> listM0 = AbstractC6552oM.m0(60, AbstractC6552oM.d0(c3060bJ, K(context, str)));
        try {
            File fileO = o(context, str);
            JSONArray jSONArray = new JSONArray();
            for (C3060bJ c3060bJ2 : listM0) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("at", c3060bJ2.a);
                jSONObject.put("user", c3060bJ2.b);
                jSONObject.put("text", c3060bJ2.c);
                jSONObject.put("attached", new JSONArray((Collection) c3060bJ2.d));
                jSONArray.put(jSONObject);
            }
            AbstractC3946ed0.q(fileO, jSONArray.toString());
        } catch (Throwable unused) {
        }
        C5468kJ.f++;
    }

    @Override // defpackage.InterfaceC4075f60
    public void a(X50 x50) {
    }

    @Override // defpackage.InterfaceC4075f60
    public void c(O2 o2) {
    }

    @Override // defpackage.InterfaceC4075f60
    public void d(W50 w50) {
    }

    @Override // defpackage.InterfaceC4075f60
    public void f() {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object h(InterfaceC4174fU interfaceC4174fU) {
        C6033mQ0 c6033mQ0;
        long jCurrentTimeMillis;
        if (interfaceC4174fU instanceof C6033mQ0) {
            c6033mQ0 = (C6033mQ0) interfaceC4174fU;
            int i = c6033mQ0.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6033mQ0.U = i - Integer.MIN_VALUE;
            } else {
                c6033mQ0 = new C6033mQ0(this, interfaceC4174fU);
            }
        } else {
            c6033mQ0 = new C6033mQ0(this, interfaceC4174fU);
        }
        Object obj = c6033mQ0.S;
        XU xu = XU.O;
        int i2 = c6033mQ0.U;
        if (i2 == 0) {
            Gg3.i(obj);
            jCurrentTimeMillis = System.currentTimeMillis() + 2500;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jCurrentTimeMillis = c6033mQ0.R;
            Gg3.i(obj);
        }
        while (System.currentTimeMillis() < jCurrentTimeMillis) {
            C7324rE0 c7324rE0 = MainActivity.n0;
            if (!MainActivity.o0) {
                return Boolean.TRUE;
            }
            c6033mQ0.R = jCurrentTimeMillis;
            c6033mQ0.U = 1;
            if (R03.b(100L, c6033mQ0) == xu) {
                return xu;
            }
        }
        C7324rE0 c7324rE1 = MainActivity.n0;
        return Boolean.valueOf(!MainActivity.o0);
    }

    @Override // defpackage.InterfaceC6916pi
    public void j(GY gy, int i, int[] iArr, EnumC8144uI0 enumC8144uI0, int[] iArr2) {
        AbstractC8255ui.b(iArr, iArr2, false);
    }

    public synchronized long t(Context context, AbstractC1120Kt1 abstractC1120Kt1, C9645zu0 c9645zu0) {
        if (V != 0 && X == abstractC1120Kt1 && AbstractC2894ag3.b(W, c9645zu0.a)) {
            return V;
        }
        long j = V;
        if (j != 0) {
            HunterSttNative.nativeClose(j);
            V = 0L;
        }
        abstractC1120Kt1.getClass();
        long jNativeOpen = HunterSttNative.nativeOpen(new File(abstractC1120Kt1.c(context), "model.onnx").getAbsolutePath(), 2);
        if (jNativeOpen != 0) {
            V = jNativeOpen;
            W = c9645zu0.a;
            X = abstractC1120Kt1;
        }
        return jNativeOpen;
    }

    public String toString() {
        switch (this.O) {
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return "AbsoluteArrangement#Left";
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0233  */
    /* JADX WARN: Code duplicated, block: B:108:0x0246  */
    /* JADX WARN: Code duplicated, block: B:110:0x025e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:111:0x025f  */
    /* JADX WARN: Code duplicated, block: B:114:0x027b  */
    /* JADX WARN: Code duplicated, block: B:116:0x0289  */
    /* JADX WARN: Code duplicated, block: B:138:0x02db  */
    /* JADX WARN: Code duplicated, block: B:139:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:142:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:145:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:149:0x0305  */
    /* JADX WARN: Code duplicated, block: B:151:0x0328  */
    /* JADX WARN: Code duplicated, block: B:153:0x0330  */
    /* JADX WARN: Code duplicated, block: B:155:0x0336  */
    /* JADX WARN: Code duplicated, block: B:158:0x033d  */
    /* JADX WARN: Code duplicated, block: B:161:0x0342  */
    /* JADX WARN: Code duplicated, block: B:163:0x034a  */
    /* JADX WARN: Code duplicated, block: B:165:0x034e  */
    /* JADX WARN: Code duplicated, block: B:167:0x0353  */
    /* JADX WARN: Code duplicated, block: B:168:0x0355  */
    /* JADX WARN: Code duplicated, block: B:171:0x0377  */
    /* JADX WARN: Code duplicated, block: B:173:0x037b  */
    /* JADX WARN: Code duplicated, block: B:175:0x0398 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:176:0x0399 A[PHI: r1
  0x0399: PHI (r1v32 java.lang.Object) = (r1v28 java.lang.Object), (r1v1 java.lang.Object) binds: [B:174:0x0396, B:15:0x0034] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:177:0x039a  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:76:0x01af  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    public Object u(InterfaceC4174fU interfaceC4174fU, Context context, String str) {
        C6301nQ0 c6301nQ0;
        Object c1785Re;
        C7191qj1 c7191qj1;
        Context context2;
        String str2;
        File file;
        C1058Ke c1058Ke;
        Object objH;
        Context context3;
        File file2;
        C7191qj1 c7191qj2;
        C1058Ke c1058Ke2;
        C2097Ue c2097Ue;
        C1577Pe c1577Pe;
        C1473Oe c1473Oe;
        C1162Le c1162Le;
        C1265Me c1265Me;
        C1265Me c1265Me2;
        C1058Ke c1058Ke3;
        C7191qj1 c7191qj3;
        C1162Le c1162Le2;
        File file3;
        Object c1369Ne;
        boolean z;
        C1265Me c1265Me3;
        C1058Ke c1058Ke4;
        C1577Pe c1577Pe2;
        C1577Pe c1577Pe3;
        boolean z2;
        C1577Pe c1577Pe4;
        boolean z3;
        C1058Ke c1058Ke5;
        if (interfaceC4174fU instanceof C6301nQ0) {
            c6301nQ0 = (C6301nQ0) interfaceC4174fU;
            int i = c6301nQ0.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6301nQ0.X = i - Integer.MIN_VALUE;
            } else {
                c6301nQ0 = new C6301nQ0(this, interfaceC4174fU);
            }
        } else {
            c6301nQ0 = new C6301nQ0(this, interfaceC4174fU);
        }
        C6301nQ0 c6301nQ1 = c6301nQ0;
        Object objH2 = c6301nQ1.V;
        XU xu = XU.O;
        int i2 = c6301nQ1.X;
        if (i2 != 0) {
            if (i2 == 1) {
                String str3 = (String) c6301nQ1.T;
                context2 = c6301nQ1.S;
                c7191qj1 = c6301nQ1.R;
                Gg3.i(objH2);
                str2 = str3;
            } else if (i2 == 2) {
                file = (File) c6301nQ1.U;
                str2 = (String) c6301nQ1.T;
                context2 = c6301nQ1.S;
                c7191qj1 = c6301nQ1.R;
                Gg3.i(objH2);
                c1058Ke = (C1058Ke) objH2;
                if (c1058Ke == null) {
                    C3624dQ0 c3624dQ0 = new C3624dQ0(str2);
                    File file4 = AbstractC3806e6.a;
                    AbstractC0094Ax.t(file.length(), "APK install: not a package (", " bytes)");
                    return c3624dQ0;
                }
                ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                C7105qQ0 c7105qQ0 = new C7105qQ0(context2, c1058Ke, null);
                c6301nQ1.R = c7191qj1;
                c6301nQ1.S = context2;
                c6301nQ1.T = file;
                c6301nQ1.U = c1058Ke;
                c6301nQ1.X = 3;
                objH = AbstractC5030if3.h(executorC8203uX, c7105qQ0, c6301nQ1);
                if (objH == xu) {
                    return xu;
                }
                context3 = context2;
                file2 = file;
                c7191qj2 = c7191qj1;
                c1058Ke2 = c1058Ke;
                objH2 = objH;
                c2097Ue = (C2097Ue) objH2;
                long jCurrentTimeMillis = System.currentTimeMillis();
                c1577Pe = c0;
                long j = c1058Ke2.c;
                c1473Oe = C1473Oe.a;
                c1162Le = C1162Le.a;
                c1265Me = C1265Me.a;
                if (c1577Pe != null) {
                    c1058Ke5 = c1577Pe.a;
                    file3 = file2;
                    if (AbstractC2894ag3.b(c1058Ke5.b, c1058Ke2.b)) {
                        c1265Me2 = c1265Me;
                        c1058Ke3 = c1058Ke2;
                        c7191qj3 = c7191qj2;
                        c1162Le2 = c1162Le;
                    } else {
                        c1265Me2 = c1265Me;
                        c1058Ke3 = c1058Ke2;
                        c7191qj3 = c7191qj2;
                        c1162Le2 = c1162Le;
                    }
                    if (c1369Ne.equals(c1265Me3)) {
                        c0 = null;
                        File file5 = AbstractC3806e6.a;
                        C1058Ke c1058Ke6 = c1058Ke3;
                        StringBuilder sbM = AbstractC0094Ax.m("APK install: ", c1058Ke6.b, " v", c1058Ke6.c);
                        sbM.append(" installed (seen by the package manager)");
                        AbstractC3806e6.c(sbM.toString());
                        return new C3089bQ0(c1058Ke6);
                    }
                    c1058Ke4 = c1058Ke3;
                    if (c1369Ne.equals(c1473Oe)) {
                        c1577Pe4 = c0;
                        if (c1577Pe4 == null) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        return new C5229jQ0(c1058Ke4, z3);
                    }
                    if (c1369Ne.equals(c1162Le2)) {
                        c1577Pe2 = c0;
                        if (c1577Pe2 != null) {
                            z2 = true;
                            if (c1577Pe2.d) {
                                c1577Pe3 = null;
                            } else {
                                c1577Pe3 = null;
                                z2 = false;
                            }
                        } else {
                            c1577Pe3 = null;
                            z2 = false;
                        }
                        c0 = c1577Pe3;
                        File file6 = AbstractC3806e6.a;
                        AbstractC3806e6.c("APK install: " + c1058Ke4.b + " backed out of the installer");
                        return new YP0(c1058Ke4, z2);
                    }
                    if (!(c1369Ne instanceof C1369Ne)) {
                        throw new C6288nN();
                    }
                    boolean z4 = ((C1369Ne) c1369Ne).a;
                    c6301nQ1.R = null;
                    c6301nQ1.S = null;
                    c6301nQ1.T = null;
                    c6301nQ1.U = null;
                    c6301nQ1.X = 4;
                    objH2 = c7191qj3.E(context3, c1058Ke4, file3, z4, c6301nQ1);
                    if (objH2 == xu) {
                        return xu;
                    }
                } else {
                    c1265Me2 = c1265Me;
                    c1058Ke3 = c1058Ke2;
                    c7191qj3 = c7191qj2;
                    c1162Le2 = c1162Le;
                    file3 = file2;
                }
                if (c2097Ue == null) {
                    z = false;
                } else {
                    z = false;
                }
                c1369Ne = new C1369Ne(z);
                c1265Me3 = c1265Me2;
                if (c1369Ne.equals(c1265Me3)) {
                    c0 = null;
                    File file7 = AbstractC3806e6.a;
                    C1058Ke c1058Ke7 = c1058Ke3;
                    StringBuilder sbM2 = AbstractC0094Ax.m("APK install: ", c1058Ke7.b, " v", c1058Ke7.c);
                    sbM2.append(" installed (seen by the package manager)");
                    AbstractC3806e6.c(sbM2.toString());
                    return new C3089bQ0(c1058Ke7);
                }
                c1058Ke4 = c1058Ke3;
                if (c1369Ne.equals(c1473Oe)) {
                    c1577Pe4 = c0;
                    if (c1577Pe4 == null) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    return new C5229jQ0(c1058Ke4, z3);
                }
                if (c1369Ne.equals(c1162Le2)) {
                    c1577Pe2 = c0;
                    if (c1577Pe2 != null) {
                        z2 = true;
                        if (c1577Pe2.d) {
                            c1577Pe3 = null;
                        } else {
                            c1577Pe3 = null;
                            z2 = false;
                        }
                    } else {
                        c1577Pe3 = null;
                        z2 = false;
                    }
                    c0 = c1577Pe3;
                    File file8 = AbstractC3806e6.a;
                    AbstractC3806e6.c("APK install: " + c1058Ke4.b + " backed out of the installer");
                    return new YP0(c1058Ke4, z2);
                }
                if (!(c1369Ne instanceof C1369Ne)) {
                    throw new C6288nN();
                }
                boolean z5 = ((C1369Ne) c1369Ne).a;
                c6301nQ1.R = null;
                c6301nQ1.S = null;
                c6301nQ1.T = null;
                c6301nQ1.U = null;
                c6301nQ1.X = 4;
                objH2 = c7191qj3.E(context3, c1058Ke4, file3, z5, c6301nQ1);
                if (objH2 == xu) {
                    return xu;
                }
            } else if (i2 == 3) {
                c1058Ke2 = (C1058Ke) c6301nQ1.U;
                File file9 = (File) c6301nQ1.T;
                context3 = c6301nQ1.S;
                C7191qj1 c7191qj4 = c6301nQ1.R;
                Gg3.i(objH2);
                file2 = file9;
                c7191qj2 = c7191qj4;
                c2097Ue = (C2097Ue) objH2;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                c1577Pe = c0;
                long j2 = c1058Ke2.c;
                c1473Oe = C1473Oe.a;
                c1162Le = C1162Le.a;
                c1265Me = C1265Me.a;
                if (c1577Pe != null) {
                    c1058Ke5 = c1577Pe.a;
                    file3 = file2;
                    if (AbstractC2894ag3.b(c1058Ke5.b, c1058Ke2.b) || c1058Ke5.c != j2) {
                        c1265Me2 = c1265Me;
                        c1058Ke3 = c1058Ke2;
                        c7191qj3 = c7191qj2;
                        c1162Le2 = c1162Le;
                    } else {
                        long j3 = c1577Pe.b;
                        if (c2097Ue != null) {
                            c7191qj3 = c7191qj2;
                            c1162Le2 = c1162Le;
                            if (c2097Ue.a == j2) {
                                c1265Me2 = c1265Me;
                                c1058Ke3 = c1058Ke2;
                                if (c2097Ue.b >= j3 - 5000) {
                                    c1265Me3 = c1265Me2;
                                    c1369Ne = c1265Me3;
                                }
                                if (c1369Ne.equals(c1265Me3)) {
                                    c0 = null;
                                    File file10 = AbstractC3806e6.a;
                                    C1058Ke c1058Ke8 = c1058Ke3;
                                    StringBuilder sbM3 = AbstractC0094Ax.m("APK install: ", c1058Ke8.b, " v", c1058Ke8.c);
                                    sbM3.append(" installed (seen by the package manager)");
                                    AbstractC3806e6.c(sbM3.toString());
                                    return new C3089bQ0(c1058Ke8);
                                }
                                c1058Ke4 = c1058Ke3;
                                if (c1369Ne.equals(c1473Oe)) {
                                    c1577Pe4 = c0;
                                    if (c1577Pe4 == null && c1577Pe4.d) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    return new C5229jQ0(c1058Ke4, z3);
                                }
                                if (c1369Ne.equals(c1162Le2)) {
                                    c1577Pe2 = c0;
                                    if (c1577Pe2 != null) {
                                        z2 = true;
                                        if (c1577Pe2.d) {
                                            c1577Pe3 = null;
                                        } else {
                                            c1577Pe3 = null;
                                            z2 = false;
                                        }
                                    } else {
                                        c1577Pe3 = null;
                                        z2 = false;
                                    }
                                    c0 = c1577Pe3;
                                    File file11 = AbstractC3806e6.a;
                                    AbstractC3806e6.c("APK install: " + c1058Ke4.b + " backed out of the installer");
                                    return new YP0(c1058Ke4, z2);
                                }
                                if (!(c1369Ne instanceof C1369Ne)) {
                                    throw new C6288nN();
                                }
                                boolean z6 = ((C1369Ne) c1369Ne).a;
                                c6301nQ1.R = null;
                                c6301nQ1.S = null;
                                c6301nQ1.T = null;
                                c6301nQ1.U = null;
                                c6301nQ1.X = 4;
                                objH2 = c7191qj3.E(context3, c1058Ke4, file3, z6, c6301nQ1);
                                if (objH2 == xu) {
                                    return xu;
                                }
                            } else {
                                c1265Me2 = c1265Me;
                                c1058Ke3 = c1058Ke2;
                            }
                        } else {
                            c1265Me2 = c1265Me;
                            c1058Ke3 = c1058Ke2;
                            c7191qj3 = c7191qj2;
                            c1162Le2 = c1162Le;
                        }
                        Long l = c1577Pe.c;
                        if (l == null || l.longValue() <= j3) {
                            long j4 = jCurrentTimeMillis2 - j3;
                            if (0 <= j4 && j4 < 180000) {
                                c1369Ne = c1473Oe;
                            }
                        } else {
                            c1369Ne = c1162Le2;
                        }
                        c1265Me3 = c1265Me2;
                        if (c1369Ne.equals(c1265Me3)) {
                            c0 = null;
                            File file12 = AbstractC3806e6.a;
                            C1058Ke c1058Ke9 = c1058Ke3;
                            StringBuilder sbM4 = AbstractC0094Ax.m("APK install: ", c1058Ke9.b, " v", c1058Ke9.c);
                            sbM4.append(" installed (seen by the package manager)");
                            AbstractC3806e6.c(sbM4.toString());
                            return new C3089bQ0(c1058Ke9);
                        }
                        c1058Ke4 = c1058Ke3;
                        if (c1369Ne.equals(c1473Oe)) {
                            c1577Pe4 = c0;
                            if (c1577Pe4 == null) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            return new C5229jQ0(c1058Ke4, z3);
                        }
                        if (c1369Ne.equals(c1162Le2)) {
                            c1577Pe2 = c0;
                            if (c1577Pe2 != null) {
                                z2 = true;
                                if (c1577Pe2.d) {
                                    c1577Pe3 = null;
                                } else {
                                    c1577Pe3 = null;
                                    z2 = false;
                                }
                            } else {
                                c1577Pe3 = null;
                                z2 = false;
                            }
                            c0 = c1577Pe3;
                            File file13 = AbstractC3806e6.a;
                            AbstractC3806e6.c("APK install: " + c1058Ke4.b + " backed out of the installer");
                            return new YP0(c1058Ke4, z2);
                        }
                        if (!(c1369Ne instanceof C1369Ne)) {
                            throw new C6288nN();
                        }
                        boolean z7 = ((C1369Ne) c1369Ne).a;
                        c6301nQ1.R = null;
                        c6301nQ1.S = null;
                        c6301nQ1.T = null;
                        c6301nQ1.U = null;
                        c6301nQ1.X = 4;
                        objH2 = c7191qj3.E(context3, c1058Ke4, file3, z7, c6301nQ1);
                        if (objH2 == xu) {
                            return xu;
                        }
                    }
                } else {
                    c1265Me2 = c1265Me;
                    c1058Ke3 = c1058Ke2;
                    c7191qj3 = c7191qj2;
                    c1162Le2 = c1162Le;
                    file3 = file2;
                }
                if (c2097Ue == null && c2097Ue.a == j2) {
                    z = true;
                } else {
                    z = false;
                }
                c1369Ne = new C1369Ne(z);
                c1265Me3 = c1265Me2;
                if (c1369Ne.equals(c1265Me3)) {
                    c0 = null;
                    File file14 = AbstractC3806e6.a;
                    C1058Ke c1058Ke10 = c1058Ke3;
                    StringBuilder sbM5 = AbstractC0094Ax.m("APK install: ", c1058Ke10.b, " v", c1058Ke10.c);
                    sbM5.append(" installed (seen by the package manager)");
                    AbstractC3806e6.c(sbM5.toString());
                    return new C3089bQ0(c1058Ke10);
                }
                c1058Ke4 = c1058Ke3;
                if (c1369Ne.equals(c1473Oe)) {
                    c1577Pe4 = c0;
                    if (c1577Pe4 == null) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    return new C5229jQ0(c1058Ke4, z3);
                }
                if (c1369Ne.equals(c1162Le2)) {
                    c1577Pe2 = c0;
                    if (c1577Pe2 != null) {
                        z2 = true;
                        if (c1577Pe2.d) {
                            c1577Pe3 = null;
                        } else {
                            c1577Pe3 = null;
                            z2 = false;
                        }
                    } else {
                        c1577Pe3 = null;
                        z2 = false;
                    }
                    c0 = c1577Pe3;
                    File file15 = AbstractC3806e6.a;
                    AbstractC3806e6.c("APK install: " + c1058Ke4.b + " backed out of the installer");
                    return new YP0(c1058Ke4, z2);
                }
                if (!(c1369Ne instanceof C1369Ne)) {
                    throw new C6288nN();
                }
                boolean z8 = ((C1369Ne) c1369Ne).a;
                c6301nQ1.R = null;
                c6301nQ1.S = null;
                c6301nQ1.T = null;
                c6301nQ1.U = null;
                c6301nQ1.X = 4;
                objH2 = c7191qj3.E(context3, c1058Ke4, file3, z8, c6301nQ1);
                if (objH2 == xu) {
                    return xu;
                }
            } else {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objH2);
            }
            return objH2;
        }
        Gg3.i(objH2);
        Context applicationContext = context.getApplicationContext();
        String string = AbstractC5868ln2.s0(AbstractC5868ln2.t0(AbstractC5868ln2.s0(str).toString(), '\"', '\'', '`')).toString();
        if (AbstractC8011tn2.u(string, "file://", false)) {
            string = AbstractC5868ln2.X("file://", string);
        }
        int length = string.length();
        C1681Qe c1681Qe = C1681Qe.a;
        if (length == 0) {
            c1785Re = c1681Qe;
        } else {
            if (string.equals("~") || AbstractC8011tn2.u(string, "~/", false)) {
                string = "/data/data/com.termux/files/home".concat(AbstractC5868ln2.X("~", string));
            } else if (AbstractC8011tn2.u(string, "$HOME/", false)) {
                string = "/data/data/com.termux/files/home".concat(AbstractC5868ln2.X("$HOME", string));
            } else if (AbstractC8011tn2.u(string, "/sdcard/", false)) {
                string = "/storage/emulated/0".concat(AbstractC5868ln2.X("/sdcard", string));
            } else if (AbstractC8011tn2.u(string, "/storage/self/primary/", false)) {
                string = "/storage/emulated/0".concat(AbstractC5868ln2.X("/storage/self/primary", string));
            } else if (AbstractC8011tn2.u(string, "/mnt/sdcard/", false)) {
                string = "/storage/emulated/0".concat(AbstractC5868ln2.X("/mnt/sdcard", string));
            } else if (AbstractC8011tn2.u(string, "/data/user/0/com.termux/", false)) {
                string = "/data/data/com.termux/".concat(AbstractC5868ln2.X("/data/user/0/com.termux/", string));
            } else if (!AbstractC8011tn2.u(string, "/", false)) {
                string = AbstractC5868ln2.y(string, '/') ? "/storage/emulated/0/".concat(string) : "/storage/emulated/0/Download/".concat(string);
            }
            while (AbstractC5868ln2.x(string, "//", false)) {
                string = AbstractC8011tn2.r(string, "//", "/", false);
            }
            List listD0 = AbstractC5868ln2.d0(string, new char[]{'/'}, 0, 6);
            if (!listD0.isEmpty()) {
                Iterator it = listD0.iterator();
                while (true) {
                    if (it.hasNext()) {
                        String str4 = (String) it.next();
                        if (AbstractC2894ag3.b(str4, "..") || AbstractC2894ag3.b(str4, ".")) {
                            c1785Re = new C1993Te(string);
                        }
                    } else if (!AbstractC8011tn2.u(string, "/storage/emulated/0/", false)) {
                        if (AbstractC8011tn2.l(string.toLowerCase(Locale.ROOT), ".apk", false)) {
                            c1785Re = new C1785Re(string);
                        } else {
                            c1785Re = new C1785Re(string);
                        }
                    } else if (AbstractC8011tn2.l(string.toLowerCase(Locale.ROOT), ".apk", false)) {
                        c1785Re = new C1785Re(string);
                    } else {
                        c1785Re = new C1785Re(string);
                    }
                }
            } else if (!AbstractC8011tn2.u(string, "/storage/emulated/0/", false) && !AbstractC8011tn2.u(string, "/data/data/com.termux/files/", false)) {
                c1785Re = new C1993Te(string);
            } else if (AbstractC8011tn2.l(string.toLowerCase(Locale.ROOT), ".apk", false) || AbstractC5868ln2.j0(string, '/', string).length() <= 4) {
                c1785Re = new C1785Re(string);
            } else {
                c1785Re = new C1889Se(string);
            }
        }
        if (c1785Re.equals(c1681Qe)) {
            return C2821aQ0.a;
        }
        if (c1785Re instanceof C1785Re) {
            return new C3624dQ0(((C1785Re) c1785Re).a);
        }
        if (c1785Re instanceof C1993Te) {
            return new C4963iQ0(((C1993Te) c1785Re).a);
        }
        if (!(c1785Re instanceof C1889Se)) {
            throw new C6288nN();
        }
        String str5 = ((C1889Se) c1785Re).a;
        ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
        C6837pQ0 c6837pQ0 = new C6837pQ0(null, applicationContext, str5);
        c6301nQ1.R = this;
        c6301nQ1.S = applicationContext;
        c6301nQ1.T = str5;
        c6301nQ1.X = 1;
        Object objH3 = AbstractC5030if3.h(executorC8203uX2, c6837pQ0, c6301nQ1);
        if (objH3 == xu) {
            return xu;
        }
        c7191qj1 = this;
        context2 = applicationContext;
        str2 = str5;
        objH2 = objH3;
        XP0 xp0 = (XP0) objH2;
        if (!(xp0 instanceof VP0)) {
            if (xp0 instanceof UP0) {
                return new C3891eQ0(str2);
            }
            if (xp0 instanceof WP0) {
                return new C5497kQ0(str2, ((WP0) xp0).a);
            }
            throw new C6288nN();
        }
        file = ((VP0) xp0).a;
        ExecutorC8203uX executorC8203uX3 = AbstractC5651l00.b;
        C6569oQ0 c6569oQ0 = new C6569oQ0(context2, str2, file, null);
        c6301nQ1.R = c7191qj1;
        c6301nQ1.S = context2;
        c6301nQ1.T = str2;
        c6301nQ1.U = file;
        c6301nQ1.X = 2;
        objH2 = AbstractC5030if3.h(executorC8203uX3, c6569oQ0, c6301nQ1);
        if (objH2 == xu) {
            return xu;
        }
        c1058Ke = (C1058Ke) objH2;
        if (c1058Ke == null) {
            C3624dQ0 c3624dQ1 = new C3624dQ0(str2);
            File file16 = AbstractC3806e6.a;
            AbstractC0094Ax.t(file.length(), "APK install: not a package (", " bytes)");
            return c3624dQ1;
        }
        ExecutorC8203uX executorC8203uX4 = AbstractC5651l00.b;
        C7105qQ0 c7105qQ1 = new C7105qQ0(context2, c1058Ke, null);
        c6301nQ1.R = c7191qj1;
        c6301nQ1.S = context2;
        c6301nQ1.T = file;
        c6301nQ1.U = c1058Ke;
        c6301nQ1.X = 3;
        objH = AbstractC5030if3.h(executorC8203uX4, c7105qQ1, c6301nQ1);
        if (objH == xu) {
            return xu;
        }
        context3 = context2;
        file2 = file;
        c7191qj2 = c7191qj1;
        c1058Ke2 = c1058Ke;
        objH2 = objH;
        c2097Ue = (C2097Ue) objH2;
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        c1577Pe = c0;
        long j5 = c1058Ke2.c;
        c1473Oe = C1473Oe.a;
        c1162Le = C1162Le.a;
        c1265Me = C1265Me.a;
        if (c1577Pe != null) {
            c1058Ke5 = c1577Pe.a;
            file3 = file2;
            if (AbstractC2894ag3.b(c1058Ke5.b, c1058Ke2.b)) {
                c1265Me2 = c1265Me;
                c1058Ke3 = c1058Ke2;
                c7191qj3 = c7191qj2;
                c1162Le2 = c1162Le;
            } else {
                c1265Me2 = c1265Me;
                c1058Ke3 = c1058Ke2;
                c7191qj3 = c7191qj2;
                c1162Le2 = c1162Le;
            }
            if (c1369Ne.equals(c1265Me3)) {
                c0 = null;
                File file17 = AbstractC3806e6.a;
                C1058Ke c1058Ke11 = c1058Ke3;
                StringBuilder sbM6 = AbstractC0094Ax.m("APK install: ", c1058Ke11.b, " v", c1058Ke11.c);
                sbM6.append(" installed (seen by the package manager)");
                AbstractC3806e6.c(sbM6.toString());
                return new C3089bQ0(c1058Ke11);
            }
            c1058Ke4 = c1058Ke3;
            if (c1369Ne.equals(c1473Oe)) {
                c1577Pe4 = c0;
                if (c1577Pe4 == null) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                return new C5229jQ0(c1058Ke4, z3);
            }
            if (c1369Ne.equals(c1162Le2)) {
                if (!(c1369Ne instanceof C1369Ne)) {
                    throw new C6288nN();
                }
                boolean z9 = ((C1369Ne) c1369Ne).a;
                c6301nQ1.R = null;
                c6301nQ1.S = null;
                c6301nQ1.T = null;
                c6301nQ1.U = null;
                c6301nQ1.X = 4;
                objH2 = c7191qj3.E(context3, c1058Ke4, file3, z9, c6301nQ1);
                if (objH2 == xu) {
                    return xu;
                }
                return objH2;
            }
            c1577Pe2 = c0;
            if (c1577Pe2 != null) {
                z2 = true;
                if (c1577Pe2.d) {
                    c1577Pe3 = null;
                } else {
                    c1577Pe3 = null;
                    z2 = false;
                }
            } else {
                c1577Pe3 = null;
                z2 = false;
            }
            c0 = c1577Pe3;
            File file18 = AbstractC3806e6.a;
            AbstractC3806e6.c("APK install: " + c1058Ke4.b + " backed out of the installer");
            return new YP0(c1058Ke4, z2);
        }
        c1265Me2 = c1265Me;
        c1058Ke3 = c1058Ke2;
        c7191qj3 = c7191qj2;
        c1162Le2 = c1162Le;
        file3 = file2;
        if (c2097Ue == null) {
            z = false;
        } else {
            z = false;
        }
        c1369Ne = new C1369Ne(z);
        c1265Me3 = c1265Me2;
        if (c1369Ne.equals(c1265Me3)) {
            c0 = null;
            File file19 = AbstractC3806e6.a;
            C1058Ke c1058Ke12 = c1058Ke3;
            StringBuilder sbM7 = AbstractC0094Ax.m("APK install: ", c1058Ke12.b, " v", c1058Ke12.c);
            sbM7.append(" installed (seen by the package manager)");
            AbstractC3806e6.c(sbM7.toString());
            return new C3089bQ0(c1058Ke12);
        }
        c1058Ke4 = c1058Ke3;
        if (c1369Ne.equals(c1473Oe)) {
            c1577Pe4 = c0;
            if (c1577Pe4 == null) {
                z3 = false;
            } else {
                z3 = false;
            }
            return new C5229jQ0(c1058Ke4, z3);
        }
        if (c1369Ne.equals(c1162Le2)) {
            if (!(c1369Ne instanceof C1369Ne)) {
                throw new C6288nN();
            }
            boolean z10 = ((C1369Ne) c1369Ne).a;
            c6301nQ1.R = null;
            c6301nQ1.S = null;
            c6301nQ1.T = null;
            c6301nQ1.U = null;
            c6301nQ1.X = 4;
            objH2 = c7191qj3.E(context3, c1058Ke4, file3, z10, c6301nQ1);
            if (objH2 == xu) {
                return xu;
            }
            return objH2;
        }
        c1577Pe2 = c0;
        if (c1577Pe2 != null) {
            z2 = true;
            if (c1577Pe2.d) {
                c1577Pe3 = null;
            } else {
                c1577Pe3 = null;
                z2 = false;
            }
        } else {
            c1577Pe3 = null;
            z2 = false;
        }
        c0 = c1577Pe3;
        File file110 = AbstractC3806e6.a;
        AbstractC3806e6.c("APK install: " + c1058Ke4.b + " backed out of the installer");
        return new YP0(c1058Ke4, z2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object v(InterfaceC4174fU interfaceC4174fU, Context context, String str) {
        C1677Qd c1677Qd;
        int i;
        C7191qj1 c7191qj1;
        Object nu1;
        if (interfaceC4174fU instanceof C1677Qd) {
            c1677Qd = (C1677Qd) interfaceC4174fU;
            int i2 = c1677Qd.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1677Qd.X = i2 - Integer.MIN_VALUE;
            } else {
                c1677Qd = new C1677Qd(this, interfaceC4174fU);
            }
        } else {
            c1677Qd = new C1677Qd(this, interfaceC4174fU);
        }
        Object obj = c1677Qd.V;
        XU xu = XU.O;
        int i3 = c1677Qd.X;
        if (i3 == 0) {
            Gg3.i(obj);
            i = 0;
            c7191qj1 = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i4 = c1677Qd.U;
            str = c1677Qd.T;
            Context context2 = c1677Qd.S;
            c7191qj1 = c1677Qd.R;
            Gg3.i(obj);
            i = i4;
            context = context2;
        }
        do {
            String strK = i == 0 ? str : AbstractC6494o8.k(str, i + 1, ", ask ");
            try {
                c7191qj1.getClass();
                nu1 = x(context, strK);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (nu1 instanceof NU1) {
                nu1 = null;
            }
            InterfaceC1573Pd interfaceC1573Pd = (InterfaceC1573Pd) nu1;
            UG2 ug2 = UG2.a;
            if (interfaceC1573Pd != null && (interfaceC1573Pd instanceof C1365Nd)) {
                boolean z = true;
                switch (((C1365Nd) interfaceC1573Pd).a) {
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                        z = false;
                    case 1:
                    case 12:
                    case TYPE_UINT32_VALUE:
                    case TYPE_ENUM_VALUE:
                    case TYPE_SFIXED32_VALUE:
                        if (z && i < 16) {
                            i++;
                            c1677Qd.R = c7191qj1;
                            c1677Qd.S = context;
                            c1677Qd.T = str;
                            c1677Qd.U = i;
                            c1677Qd.X = 1;
                        }
                        break;
                    default:
                        throw null;
                }
            }
            return ug2;
        } while (R03.b(900000L, c1677Qd) != xu);
        return xu;
    }

    public void y(Context context, String str, String str2) {
        if (AbstractC8011tn2.o(str2)) {
            return;
        }
        S(context, str, new C3060bJ(System.currentTimeMillis(), false, str2, Q50.O));
    }

    public C7191qj1(Set set) {
        this.O = 0;
        new HashMap();
        new HashMap();
        Iterator it = set.iterator();
        if (it.hasNext()) {
            AbstractC9355yo2.m(it.next());
            throw null;
        }
    }
}
