package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class Yf3 {
    public static Xf3 a(FC0 fc0, BC0 bc0) {
        if (bc0.g && fc0 != FC0.O) {
            return new AC0(CC0.U);
        }
        FC0 fc1 = FC0.Q;
        C9460zC0 c9460zC0 = C9460zC0.a;
        if (fc0 != fc1) {
            return c9460zC0;
        }
        if (!bc0.a) {
            return new AC0(CC0.O);
        }
        if (!bc0.b) {
            return new AC0(CC0.P);
        }
        if (!bc0.c) {
            return new AC0(CC0.Q);
        }
        if (bc0.e) {
            return new AC0(CC0.R);
        }
        if (bc0.d) {
            return bc0.f < 1 ? new AC0(CC0.T) : c9460zC0;
        }
        return new AC0(CC0.S);
    }

    public static ArrayList b(String str) {
        List listD0 = AbstractC5868ln2.d0(str, new char[]{'|'}, 0, 6);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listD0, 10));
        Iterator it = listD0.iterator();
        while (it.hasNext()) {
            arrayList.add(i((String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public static boolean c(String str, String str2, String str3) {
        ArrayList<String> arrayListB = b(str);
        if (arrayListB.isEmpty()) {
            return false;
        }
        String strI = i(str2);
        String strI2 = i(str3);
        if (arrayListB.isEmpty()) {
            return false;
        }
        for (String str4 : arrayListB) {
            if ((strI2.length() > 0 && (AbstractC5868ln2.x(strI2, str4, false) || AbstractC5868ln2.x(str4, strI2, false))) || (strI.length() > 0 && AbstractC5868ln2.x(strI, AbstractC8011tn2.r(str4, " ", "", false), false))) {
                return true;
            }
        }
        return false;
    }

    public static String d(AbstractC6651oi2 abstractC6651oi2) {
        String str;
        String str2;
        String str3;
        String str4 = abstractC6651oi2.a.a.P;
        if (!(abstractC6651oi2 instanceof C6115mi2)) {
            if (abstractC6651oi2 instanceof C5847li2) {
                return NK.h(AbstractC6079mb1.i(str4, ": "), ((C5847li2) abstractC6651oi2).b, " (maine post NAHI kiya).");
            }
            if (abstractC6651oi2 instanceof C5044ii2) {
                str3 = " phone me hai hi nahi.";
            } else if (abstractC6651oi2 instanceof C5579ki2) {
                str3 = ": reel wala screen video ke saath khula hi nahi — net slow ho sakta hai ya video bahut badi hai. Kuch post nahi hua, dobara bol sakte ho.";
            } else {
                if (!(abstractC6651oi2 instanceof C6383ni2)) {
                    if (!(abstractC6651oi2 instanceof C5311ji2)) {
                        throw new C6288nN();
                    }
                    StringBuilder sbI = AbstractC6079mb1.i(str4, ": ");
                    sbI.append(((C5311ji2) abstractC6651oi2).b);
                    return sbI.toString();
                }
                str = ": Share daba to diya par confirm nahi hua ki reel gayi. ";
                str2 = " me khud dekh lo — main dobara nahi dabaungi, warna do baar post ho jayegi.";
            }
            return AbstractC3708dj.j(str4, str3);
        }
        if (((C6115mi2) abstractC6651oi2).b) {
            str = ": Share ho gaya — screen dekh ke confirm kiya ki reel upload ho rahi hai ya lag chuki hai. Badi video me upload ko kuch minute lagte hain; tab tak ";
            str2 = " band mat karna.";
        } else {
            str = ": Share daba diya aur reel wala screen band ho gaya, par screen dekh ke pakka nahi kar payi — ek baar ";
            str2 = " me dekh lena.";
        }
        return AbstractC7055qD2.k(str4, str, str4, str2);
    }

    public static String e(AbstractC6651oi2 abstractC6651oi2) {
        String str;
        String str2 = abstractC6651oi2.a.a.P;
        if (abstractC6651oi2 instanceof C5044ii2) {
            str = " phone me hai hi nahi — reel editor khula nahi.";
        } else {
            if (abstractC6651oi2 instanceof C5311ji2) {
                return NK.h(AbstractC6079mb1.i(str2, ": "), ((C5311ji2) abstractC6651oi2).b, " Reel editor khula nahi, kuch post nahi hua.");
            }
            if (!(abstractC6651oi2 instanceof C5579ki2)) {
                return d(abstractC6651oi2);
            }
            str = " ka reel editor video ke saath khula hi nahi — net slow ho sakta hai ya video bahut badi hai. Kuch post nahi hua; ek baar dobara try kar sakti ho.";
        }
        return AbstractC3708dj.j(str2, str);
    }

    public static String f(EnumC2778aF1 enumC2778aF1, String str, Xf3 xf3) {
        String str2;
        String str3;
        String strE = AbstractC6079mb1.e(xf3 instanceof C7369rP1 ? "sabse nayi video '" : "video '", str, "'");
        int iOrdinal = enumC2778aF1.ordinal();
        if (iOrdinal == 0) {
            str2 = "Instagram ka reel editor khul gaya hai aur usme ";
            str3 = " load hai. Abhi kuch post NAHI hua, aur koi doosri video mat lo. Aage tum khud chalo: read_screen_elements se dekho, phir tap_element / type_text. Editor me: neeche-daayein 'Next'; 'Edit video'; aur ek row me Add audio, Add text, Voiceover, Captions, Add sticker. 'Next' ke baad 'New reel' screen: caption field ('Write a caption and add hashtags…'), 'Tag people', 'Add location', 'Add AI label', 'Save draft' aur 'Share'. NIYAM: Share dabane se PEHLE user ko caption aur kya post hoga wo batao aur saaf 'haan' ka intezaar karo. Share ek hi baar dabao. \"Post ho gayi\" tabhi bolo jab screen pe upload ya posted dikhe. Chhodna ho to: Back, Back, phir 'Start over', phir 'Back to Home' — adhoori reel screen pe mat chhodo.";
        } else {
            if (iOrdinal != 1) {
                throw new C6288nN();
            }
            str2 = "Facebook ka reel composer khul gaya hai aur usme ";
            str3 = " load hai. Abhi kuch post NAHI hua, aur koi doosri video mat lo. Facebook ke ye screens naape nahi gaye hain, isliye har step pe read_screen_elements se padh kar hi chalo (labels na dikhen to screen share se dekho): aam taur pe Next, phir description field, phir publish button. 'Share to …' wale switch, Boost aur Accounts Center ko mat chhuo. NIYAM: Share dabane se PEHLE user ko caption aur kya post hoga wo batao aur saaf 'haan' ka intezaar karo. Share ek hi baar dabao. \"Post ho gayi\" tabhi bolo jab screen pe upload ya posted dikhe. Chhodna ho to Back dabao aur 'Discard' lo — adhoori reel screen pe mat chhodo.";
        }
        return AbstractC6079mb1.e(str2, strE, str3);
    }

    public static FC0 g(FC0 fc0, BC0 bc0) {
        FC0 fc1;
        if (bc0.g) {
            fc1 = FC0.O;
        } else {
            FC0 fc2 = FC0.Q;
            fc1 = a(fc2, bc0) instanceof C9460zC0 ? fc2 : FC0.P;
        }
        return fc0.ordinal() <= fc1.ordinal() ? fc0 : fc1;
    }

    public static KA h(C9124xy c9124xy) {
        ArrayList arrayList = new ArrayList();
        CameraCharacteristics.Key key = CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL;
        Integer num = (Integer) c9124xy.a(key);
        if (num != null && num.intValue() == 2) {
            arrayList.add(new C4069f5(c9124xy));
        }
        HashSet hashSet = C7860tE0.a;
        String str = Build.DEVICE;
        Locale locale = Locale.US;
        if (hashSet.contains(str.toLowerCase(locale))) {
            arrayList.add(new C7860tE0());
        }
        Integer num2 = (Integer) c9124xy.a(key);
        if (num2 != null && num2.intValue() == 2) {
            arrayList.add(new C5101ix(c9124xy));
        }
        List list = C1027Jw0.a;
        String str2 = Build.MODEL;
        if (C1027Jw0.a.contains(str2.toUpperCase(locale)) && ((Integer) c9124xy.a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
            arrayList.add(new C1027Jw0());
        }
        List list2 = C7253qz.a;
        if (C7253qz.a.contains(str2.toUpperCase(locale)) && ((Integer) c9124xy.a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
            arrayList.add(new C7253qz());
        }
        String str3 = Build.BRAND;
        if (("motorola".equalsIgnoreCase(str3) && "MotoG3".equalsIgnoreCase(str2)) || (("samsung".equalsIgnoreCase(str3) && "SM-G532F".equalsIgnoreCase(str2)) || ("samsung".equalsIgnoreCase(str3) && "SM-J700F".equalsIgnoreCase(str2)))) {
            arrayList.add(new C6067mY2());
        }
        Iterator it = C5289je0.a.iterator();
        while (it.hasNext()) {
            if (Build.MODEL.toUpperCase(Locale.US).startsWith((String) it.next())) {
                if (((Integer) c9124xy.a(CameraCharacteristics.LENS_FACING)).intValue() != 1) {
                    break;
                }
                arrayList.add(new C5289je0());
                break;
            }
        }
        if (Build.BRAND.equalsIgnoreCase("SAMSUNG") && Build.VERSION.SDK_INT < 33 && ((Integer) c9124xy.a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
            arrayList.add(new C5675l5());
        }
        CameraCharacteristics.Key key2 = CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL;
        Integer num3 = (Integer) c9124xy.a(key2);
        if (num3 != null && num3.intValue() == 2) {
            arrayList.add(new TQ());
        }
        Integer num4 = (Integer) c9124xy.a(key2);
        if (num4 != null && num4.intValue() == 2) {
            arrayList.add(new KK1());
        }
        Integer num5 = (Integer) c9124xy.a(key2);
        if (num5 != null && num5.intValue() == 2) {
            arrayList.add(new AA());
        }
        List list3 = C0507Ew0.a;
        String str4 = Build.MODEL;
        Locale locale2 = Locale.US;
        boolean z = C0507Ew0.b.contains(str4.toLowerCase(locale2)) && ((Integer) c9124xy.a(CameraCharacteristics.LENS_FACING)).intValue() == 0;
        boolean zContains = C0507Ew0.a.contains(str4.toLowerCase(locale2));
        if (z || zContains) {
            arrayList.add(new C0507Ew0());
        }
        List list4 = C1131Kw0.a;
        if (C1131Kw0.a.contains(str4.toLowerCase(locale2)) && ((Integer) c9124xy.a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
            arrayList.add(new C1131Kw0());
        }
        List list5 = C0299Cw0.a;
        if (C0299Cw0.a.contains(str4.toLowerCase(locale2)) && ((Integer) c9124xy.a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
            arrayList.add(new C0299Cw0());
        }
        return new KA(arrayList);
    }

    public static String i(String str) {
        if (str == null || AbstractC8011tn2.o(str)) {
            return "";
        }
        StringBuilder sb = new StringBuilder(str.length());
        String lowerCase = str.toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        boolean z = true;
        for (int i = 0; i < length; i++) {
            char cCharAt = lowerCase.charAt(i);
            if (Character.isLetterOrDigit(cCharAt)) {
                sb.append(cCharAt);
                z = false;
            } else if (!z) {
                sb.append(' ');
                z = true;
            }
        }
        return AbstractC6494o8.l(sb);
    }

    public static boolean j(String str, String str2) {
        String strE = AbstractC6079mb1.e(" ", i(str2), " ");
        if (AbstractC8011tn2.o(strE)) {
            return false;
        }
        for (String str3 : b(str)) {
            if (AbstractC6494o8.q(" ", str3, " ", strE, false)) {
                return true;
            }
            List listD0 = AbstractC5868ln2.d0(str3, new char[]{' '}, 0, 6);
            if (listD0.size() >= 2) {
                if (!listD0.isEmpty()) {
                    Iterator it = listD0.iterator();
                    while (it.hasNext()) {
                        if (!AbstractC6494o8.q(" ", (String) it.next(), " ", strE, false)) {
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }
}
