package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class K73 {
    public static String a(String str, List list, boolean z) {
        boolean z2;
        String string;
        String str2;
        String str3 = str.equals("front") ? "front camera" : "back camera";
        if (list.isEmpty()) {
            return str3.concat(" me koi chehra nahi dikha. User ko bolo camera chehre ki taraf kare, roshni me, aur phir poochhe. Kisi ka naam mat lo.");
        }
        if (list.isEmpty()) {
            z2 = true;
        } else {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    EnumC2866ab0 enumC2866ab0 = ((P90) it.next()).b.a;
                    if (enumC2866ab0 == EnumC2866ab0.O || enumC2866ab0 == EnumC2866ab0.P) {
                        z2 = false;
                    }
                } else {
                    z2 = true;
                }
            }
        }
        if (str.equals("front") && z && z2) {
            if (list.isEmpty()) {
                str2 = "Chehra bahut door/chhota hai — user ko paas aane ko bolo. ";
            } else {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    if (((P90) it2.next()).b.a != EnumC2866ab0.R) {
                        str2 = "Agar ye user khud hai to seedha bolo: 'abhi pehchan nahi paayi — roshni chehre pe rakho, phone seedha saamne, phir dobara bolo mujhe pehchano'. ";
                    }
                }
                str2 = "Chehra bahut door/chhota hai — user ko paas aane ko bolo. ";
            }
            return AbstractC7055qD2.k(str3, " me chehra dikha par saved logon me se koi nahi mila (score bar se neeche). ", str2, "Do baar bhi na ho to Settings → Advanced → Faces me 'Mera face dobara scan karo' batao. Kisi ka naam guess mat karo, aur 'anjaan aadmi' mat kaho.");
        }
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            C3401cb0 c3401cb0 = ((P90) it3.next()).b;
            C3134bb0 c3134bb0 = c3401cb0.b;
            int iOrdinal = c3401cb0.a.ordinal();
            if (iOrdinal == 0) {
                String strH = h(c3134bb0.c);
                String strD = d(c3134bb0.a);
                StringBuilder sb = new StringBuilder();
                AbstractC0707Gu0.p(sb, c3134bb0.b, " (", strH, ") — pakka");
                sb.append(strD);
                string = sb.toString();
            } else if (iOrdinal == 1) {
                string = NK.h(new StringBuilder("shayad "), c3134bb0.b, " — pakka nahi");
            } else if (iOrdinal == 2) {
                string = "ek anjaan chehra (saved nahi hai)";
            } else {
                if (iOrdinal != 3) {
                    throw new C6288nN();
                }
                string = "ek chehra bahut door/chhota hai — paas aane ko bolo";
            }
            arrayList.add(string);
        }
        int size = list.size();
        String str4 = size == 1 ? "a" : "e";
        String strQ = AbstractC6552oM.Q(arrayList, "; ", null, null, null, 62);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str3);
        sb2.append(" me ");
        sb2.append(size);
        sb2.append(" chehr");
        sb2.append(str4);
        return AbstractC1329Mu.i(": ", strQ, ". Sirf 'pakka' waale ka naam seedha lo; 'shayad' waale ke liye bolo ki pakka nahi; anjaan ka naam kabhi guess mat karo.", sb2);
    }

    public static EnumC4043f b(C9174y80 c9174y80) {
        EnumC4043f enumC4043f = EnumC4043f.R;
        switch (c9174y80.b) {
            case 2:
            case 3:
            case 9:
            case TYPE_UINT32_VALUE:
            case TYPE_ENUM_VALUE:
                return enumC4043f;
            case 4:
            case 5:
            case 6:
            case 7:
                return EnumC4043f.Q;
            case 8:
            case 11:
            case 12:
            case TYPE_SFIXED32_VALUE:
            default:
                return EnumC4043f.T;
            case 10:
                String str = c9174y80.c;
                if (str == null) {
                    str = "";
                }
                String lowerCase = str.toLowerCase(Locale.ROOT);
                if (AbstractC5868ln2.x(lowerCase, "fully stop", false) || AbstractC5868ln2.x(lowerCase, "[stop app]", false)) {
                    return EnumC4043f.O;
                }
                return (AbstractC5868ln2.x(lowerCase, "from pid", false) || AbstractC5868ln2.x(lowerCase, "[force stop]", false) || AbstractC5868ln2.x(lowerCase, "remove task", false) || AbstractC5868ln2.x(lowerCase, "clear data", false)) ? EnumC4043f.P : enumC4043f;
            case 16:
                return EnumC4043f.S;
        }
    }

    public static InterfaceC6123mk1 c() {
        return T03.h(UG2.a, C8770wd3.X);
    }

    public static String d(String str) {
        Object nu1;
        try {
            C9561zb0 c9561zb0 = C9561zb0.a;
            nu1 = C9561zb0.a(str);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        C1404Nm2 c1404Nm2 = (C1404Nm2) nu1;
        if (c1404Nm2 == null) {
            return "";
        }
        String str2 = c1404Nm2.g;
        return AbstractC8011tn2.o(str2) ? "" : AbstractC6079mb1.e(" [phone contact: '", str2, "' — user bole to isi naam se call/WhatsApp kar sakti ho]");
    }

    public static String e(List list) {
        String string;
        if (list.isEmpty()) {
            return "Saved chehron me se koi is photo me nahi mila (koi chehra dikha hi nahi).";
        }
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C3401cb0 c3401cb0 = ((P90) it.next()).b;
            C3134bb0 c3134bb0 = c3401cb0.b;
            int iOrdinal = c3401cb0.a.ordinal();
            if (iOrdinal == 0) {
                String strH = h(c3134bb0.c);
                String strD = d(c3134bb0.a);
                StringBuilder sb = new StringBuilder();
                AbstractC0707Gu0.p(sb, c3134bb0.b, " (", strH, ") — pakka");
                sb.append(strD);
                string = sb.toString();
            } else if (iOrdinal == 1) {
                string = NK.h(new StringBuilder("shayad "), c3134bb0.b, " — pakka nahi");
            } else if (iOrdinal == 2) {
                string = "ek anjaan chehra (saved nahi hai)";
            } else {
                if (iOrdinal != 3) {
                    throw new C6288nN();
                }
                string = "ek chehra bahut chhota hai, pehchana nahi ja sakta";
            }
            arrayList.add(string);
        }
        return NK.h(AbstractC0094Ax.k("Is photo me ", list.size(), " chehr", list.size() == 1 ? "a" : "e", ": "), AbstractC6552oM.Q(arrayList, "; ", null, null, null, 62), ". Sirf 'pakka' waalon ka naam lo; anjaan ka naam guess mat karo.");
    }

    public static String f(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C3401cb0 c3401cb0 = ((P90) it.next()).b;
            C3134bb0 c3134bb0 = c3401cb0.b;
            String strH = null;
            if (c3134bb0 != null) {
                int iOrdinal = c3401cb0.a.ordinal();
                String str = c3134bb0.a;
                if (iOrdinal == 0) {
                    strH = str;
                } else if (iOrdinal == 1) {
                    strH = AbstractC1329Mu.h("?", str);
                }
            }
            if (strH != null) {
                arrayList.add(strH);
            }
        }
        return AbstractC6552oM.Q(AbstractC6552oM.j0(arrayList), ",", null, null, null, 62);
    }

    public static C9174y80 g(List list, long j) {
        Object next = null;
        if (list.isEmpty()) {
            return null;
        }
        if (j <= 0) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    long j2 = ((C9174y80) next).a;
                    do {
                        Object next2 = it.next();
                        long j3 = ((C9174y80) next2).a;
                        if (j2 < j3) {
                            next = next2;
                            j2 = j3;
                        }
                    } while (it.hasNext());
                }
            }
            return (C9174y80) next;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((C9174y80) obj).a >= j) {
                arrayList.add(obj);
            }
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            next = it2.next();
            if (it2.hasNext()) {
                long j4 = ((C9174y80) next).a;
                do {
                    Object next3 = it2.next();
                    long j5 = ((C9174y80) next3).a;
                    if (j4 > j5) {
                        next = next3;
                        j4 = j5;
                    }
                } while (it2.hasNext());
            }
        }
        return (C9174y80) next;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x004b A[RETURN, SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String h(String str) {
        switch (str.hashCode()) {
            case -1266283874:
                if (str.equals("friend")) {
                    return "dost";
                }
                return "family";
            case -792929080:
                if (str.equals("partner")) {
                    return "partner";
                }
                return "family";
            case 3029869:
                if (str.equals("boss")) {
                    return "owner";
                }
                return "family";
            case 94631196:
                if (str.equals("child")) {
                    return "bachcha";
                }
                return "family";
            case 106069776:
                if (str.equals("other")) {
                    return "jaan-pehchaan";
                }
                return "family";
            case 1883419567:
                if (str.equals("colleague")) {
                    return "office wale";
                }
                return "family";
            default:
                return "family";
        }
    }
}
