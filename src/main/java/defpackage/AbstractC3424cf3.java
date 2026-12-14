package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: cf3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3424cf3 {
    public static String a(InterfaceC9305yd2 interfaceC9305yd2) {
        if (interfaceC9305yd2 instanceof C7697sd2) {
            return null;
        }
        if (interfaceC9305yd2.equals(C7965td2.a)) {
            return "This box has a password. Type it to add the box.";
        }
        if (interfaceC9305yd2.equals(C9037xd2.a)) {
            return "Wrong password. If it was forgotten, hold the button on the box for 5 seconds — the password goes back to \"admin\".";
        }
        if (interfaceC9305yd2 instanceof C7162qd2) {
            int i = ((C7162qd2) interfaceC9305yd2).a;
            return i > 0 ? AbstractC1329Mu.g("Too many wrong passwords — the box takes none for ", i, " seconds. Wait, then try again.") : "Too many wrong passwords — the box is locked for a minute. Wait, then try again.";
        }
        if (interfaceC9305yd2.equals(C6090md2.a)) {
            return "That is not a Box ID. It looks like 70:4B:CA:6D:B1:5C — 12 letters and numbers.";
        }
        if (interfaceC9305yd2.equals(C8501vd2.a)) {
            return "No box with this ID has ever been online. Check the ID — or, if the box has never had WiFi, add it from next to it.";
        }
        if (interfaceC9305yd2.equals(C6626od2.a)) {
            return "The box is not connected to the internet right now — check its power and WiFi.";
        }
        if (interfaceC9305yd2.equals(C6894pd2.a)) {
            return "This box still has the default password, which only works next to it. Add it on its own WiFi or over Bluetooth — or ask whoever has it to set a password first.";
        }
        if (interfaceC9305yd2.equals(C8233ud2.a)) {
            return "No internet on this phone.";
        }
        if (interfaceC9305yd2.equals(C7429rd2.a)) {
            return "The box didn't answer — try again.";
        }
        if (interfaceC9305yd2.equals(C8769wd2.a)) {
            return "The box can't be reached from here — check its power, and that it is on WiFi.";
        }
        if (interfaceC9305yd2 instanceof C6358nd2) {
            return b(((C6358nd2) interfaceC9305yd2).a);
        }
        throw new C6288nN();
    }

    public static String b(EnumC3468cq enumC3468cq) {
        switch (enumC3468cq.ordinal()) {
            case 0:
                return "This phone doesn't have Bluetooth LE.";
            case 1:
                return "Maya".concat(" isn't allowed to use Bluetooth yet.");
            case 2:
                return "Bluetooth is switched off.";
            case 3:
                return "Couldn't connect. Move closer and check the box has power. If another phone is connected to it over Bluetooth, close the app there first.";
            case 4:
                return "That device didn't answer like a MAYA box.";
            case 5:
                return "Wrong password. If it was forgotten, hold the button on the box for 5 seconds — the password goes back to \"admin\".";
            case 6:
                return "The box's password was changed — enter the new one.";
            case 7:
                return "The box was reset with its button. Tap the button on the box once and it is added back by itself.";
            case 8:
                return "This box still has the default password, and over Bluetooth that only works for 5 minutes after its button is pressed. Press the button on the box once, then try again.";
            case 9:
                return "Too many wrong passwords — the box is locked for a minute. Wait, then try again.";
            case 10:
                return "This box has a password. Type it to add the box.";
            case 11:
                return "This box has old firmware (before 1.5) and can't be used over Bluetooth. Update the box.";
            case 12:
                return "The Bluetooth connection dropped. Try again.";
            default:
                throw new C6288nN();
        }
    }

    /* JADX WARN: Code duplicated, block: B:132:0x0434  */
    /* JADX WARN: Code duplicated, block: B:133:0x0437  */
    /* JADX WARN: Code duplicated, block: B:18:0x004a  */
    public static C5750lM1 c(BL1 bl1, ArrayList arrayList, ArrayList arrayList2, C6286nM1 c6286nM1, long j, C8505ve1 c8505ve1, boolean z) {
        boolean z2;
        int i;
        int i2;
        C6286nM1 c6286nM2;
        int i3;
        int size;
        String string;
        String strF;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            C3952ee1 c3952ee1 = (C3952ee1) obj;
            if (!c3952ee1.b() && (!AbstractC8011tn2.o(c3952ee1.b))) {
                arrayList3.add(obj);
            }
        }
        if (z || c6286nM1 == null) {
            z2 = true;
        } else {
            long j2 = c6286nM1.a;
            if (j - j2 >= 86400000 || j < j2) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        if (z2) {
            List list = GL1.a;
            String strC = GL1.c(bl1, 3000);
            List<C6018mM1> listK0 = AbstractC6552oM.k0(arrayList, new C0002Aa(new C9086xo1(19), 25));
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList4 = new ArrayList();
            for (C6018mM1 c6018mM1 : listK0) {
                String strE = e(c6018mM1, c8505ve1);
                if (strE.length() + sb.length() + 1 > 1200) {
                    break;
                }
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(strE);
                arrayList4.add(Long.valueOf(c6018mM1.a));
            }
            int length = 12500 - ((sb.length() + (strC.length() + 79)) + 18);
            ArrayList arrayList5 = new ArrayList();
            for (C3952ee1 c3952ee2 : AbstractC6552oM.k0(arrayList3, new C0002Aa(new EL0(3, j), 26))) {
                int length2 = f(c3952ee2, c8505ve1).length() + 1;
                if (length2 <= length) {
                    length -= length2;
                    arrayList5.add(c3952ee2);
                }
            }
            C2494Xz0 c2494Xz0V0 = AbstractC6552oM.v0(AbstractC9041xe1.a);
            int iF = PU0.f(AbstractC7088qM.r(c2494Xz0V0, 10));
            if (iF < 16) {
                iF = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iF);
            Iterator it = c2494Xz0V0.iterator();
            while (true) {
                B30 b30 = (B30) it;
                if (!b30.P.hasNext()) {
                    break;
                }
                C2390Wz0 c2390Wz0 = (C2390Wz0) b30.next();
                linkedHashMap.put((String) c2390Wz0.b, Integer.valueOf(c2390Wz0.a));
            }
            List listK1 = AbstractC6552oM.k0(arrayList5, new C0002Aa(new C0002Aa(new SV0(linkedHashMap, 1), 27), 28));
            ArrayList arrayList6 = new ArrayList(AbstractC7088qM.r(listK1, 10));
            Iterator it2 = listK1.iterator();
            while (it2.hasNext()) {
                arrayList6.add(Long.valueOf(((C3952ee1) it2.next()).a));
                arrayList4 = arrayList4;
            }
            i = 10;
            i2 = 3000;
            c6286nM2 = new C6286nM1(j, strC, sb.toString(), arrayList4, arrayList6);
        } else {
            i = 10;
            i2 = 3000;
            c6286nM2 = c6286nM1;
        }
        StringBuilder sb2 = new StringBuilder("[MEMORY]");
        String str = c6286nM2.b;
        d(sb2, "## Profile card (user ke baare me)", str);
        d(sb2, "## Documents user ne diye (rakhe hue)", c6286nM2.c);
        int iF2 = PU0.f(AbstractC7088qM.r(arrayList3, i));
        if (iF2 < 16) {
            iF2 = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iF2);
        for (Object obj2 : arrayList3) {
            linkedHashMap2.put(Long.valueOf(((C3952ee1) obj2).a), obj2);
        }
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        List list2 = c6286nM2.e;
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            long jLongValue = ((Number) it3.next()).longValue();
            C3952ee1 c3952ee3 = (C3952ee1) linkedHashMap2.get(Long.valueOf(jLongValue));
            if (c3952ee3 != null) {
                arrayList7.add(Long.valueOf(jLongValue));
                strF = f(c3952ee3, c8505ve1);
            } else {
                strF = null;
            }
            if (strF != null) {
                arrayList8.add(strF);
            }
        }
        d(sb2, "## Yaadein", AbstractC6552oM.Q(arrayList8, "\n", null, null, null, 62));
        ArrayList arrayList9 = new ArrayList();
        List list3 = GL1.a;
        String strC2 = GL1.c(bl1, i2);
        List listS = AbstractC5868ln2.S(str);
        ArrayList arrayList10 = new ArrayList();
        for (Object obj3 : listS) {
            if (!AbstractC8011tn2.o((String) obj3)) {
                arrayList10.add(obj3);
            }
        }
        Set<String> setT0 = AbstractC6552oM.t0(arrayList10);
        List listS2 = AbstractC5868ln2.S(strC2);
        ArrayList<String> arrayList11 = new ArrayList();
        for (Object obj4 : listS2) {
            if (!AbstractC8011tn2.o((String) obj4)) {
                arrayList11.add(obj4);
            }
        }
        for (String str2 : arrayList11) {
            if (!setT0.contains(str2)) {
                arrayList9.add("- Card update: " + str2);
            }
        }
        ArrayList arrayList12 = new ArrayList(AbstractC7088qM.r(arrayList11, 10));
        for (String str3 : arrayList11) {
            arrayList12.add(AbstractC5868ln2.l0(str3, ':', str3));
        }
        Set setT1 = AbstractC6552oM.t0(arrayList12);
        for (String str4 : setT0) {
            String strL0 = AbstractC5868ln2.l0(str4, ':', str4);
            if (!setT1.contains(strL0)) {
                arrayList9.add("- Card update: " + strL0 + " hata diya gaya");
            }
        }
        for (C6018mM1 c6018mM2 : AbstractC6552oM.k0(arrayList, new C0002Aa(new C9086xo1(17), 23))) {
            boolean z3 = z2;
            if (!c6286nM2.d.contains(Long.valueOf(c6018mM2.a))) {
                arrayList9.add("- Naya document: " + e(c6018mM2, c8505ve1));
            }
            z2 = z3;
        }
        boolean z4 = z2;
        HashSet hashSetO0 = AbstractC6552oM.o0(list2);
        ArrayList arrayList13 = new ArrayList();
        for (Object obj5 : arrayList3) {
            C3952ee1 c3952ee4 = (C3952ee1) obj5;
            if (!hashSetO0.contains(Long.valueOf(c3952ee4.a)) && c3952ee4.d > c6286nM2.a) {
                arrayList13.add(obj5);
            }
        }
        List<C3952ee1> listK2 = AbstractC6552oM.k0(arrayList13, new C0002Aa(new C9086xo1(18), 24));
        HashMap map = new HashMap();
        for (C3952ee1 c3952ee5 : listK2) {
            map.put(Integer.valueOf(arrayList9.size()), Long.valueOf(c3952ee5.a));
            arrayList9.add(f(c3952ee5, c8505ve1));
        }
        if (!arrayList9.isEmpty()) {
            i3 = 0;
            if (((String) arrayList9.get(0)).length() + sb2.length() + 31 <= 15000) {
                sb2.append("\n## Nayi yaadein (latest last)");
                Iterator it4 = arrayList9.iterator();
                int i4 = 0;
                while (true) {
                    if (it4.hasNext()) {
                        int i5 = i4 + 1;
                        String str5 = (String) it4.next();
                        if (str5.length() + sb2.length() + 1 > 15000) {
                            size = arrayList9.size() - i4;
                            break;
                        }
                        sb2.append('\n');
                        sb2.append(str5);
                        Long l = (Long) map.get(Integer.valueOf(i4));
                        if (l != null) {
                            arrayList7.add(l);
                        }
                        i4 = i5;
                    }
                }
            } else {
                size = arrayList9.size();
            }
            if (sb2.length() == 8) {
                string = "";
            } else {
                string = sb2.toString();
            }
            return new C5750lM1(string, c6286nM2, z4, arrayList7, size);
        }
        i3 = 0;
        size = i3;
        if (sb2.length() == 8) {
            string = "";
        } else {
            string = sb2.toString();
        }
        return new C5750lM1(string, c6286nM2, z4, arrayList7, size);
    }

    public static final void d(StringBuilder sb, String str, String str2) {
        if (AbstractC8011tn2.o(str2)) {
            return;
        }
        sb.append('\n');
        sb.append(str);
        sb.append('\n');
        sb.append(str2);
    }

    public static String e(C6018mM1 c6018mM1, C8505ve1 c8505ve1) {
        Object objK = c8505ve1.k(Long.valueOf(c6018mM1.c));
        String str = c6018mM1.d;
        return "- " + c6018mM1.b + " (" + objK + ")" + (AbstractC8011tn2.o(str) ^ true ? ": ".concat(str) : "");
    }

    public static String f(C3952ee1 c3952ee1, C8505ve1 c8505ve1) {
        String str;
        String str2 = c3952ee1.e;
        if (AbstractC2894ag3.b(str2, "pc")) {
            str = "PC · ";
        } else {
            str = AbstractC2894ag3.b(str2, "android") ? "Phone · " : "";
        }
        String str3 = AbstractC2894ag3.b(c3952ee1.l, "document") ? "document · " : "";
        Object objK = c8505ve1.k(Long.valueOf(c3952ee1.d));
        StringBuilder sb = new StringBuilder("- ");
        AbstractC0707Gu0.p(sb, c3952ee1.b, " (", str3, str);
        sb.append(objK);
        sb.append(")");
        return sb.toString();
    }

    public abstract void g(InterfaceC1446Nx0 interfaceC1446Nx0);

    public abstract void h(C0195Bw0 c0195Bw0);
}
