package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: Bl1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0152Bl1 {
    public static final List a = AbstractC6820pM.i("whatsapp", "youtube", "instagram", "facebook", "telegram", "twitter", "snapchat", "linkedin", "google", "gmail", "chrome", "netflix", "hotstar", "spotify", "amazon", "flipkart", "paytm", "phonepe", "zomato", "swiggy", "truecaller", "chatgpt", "gemini", "claude", "copilot", "deepseek", "openai", "jarvis", "bluetooth", "hotspot", "ethernet", "router", "modem", "charger", "adapter", "earphone", "headphone", "earbuds", "speaker", "microphone", "keyboard", "monitor", "printer", "laptop", "computer", "motherboard", "processor", "graphics", "gigabyte", "megabyte", "terabyte", "nvidia", "intel", "ryzen", "geforce", "radeon", "android", "windows", "linux", "github", "python", "javascript", "kotlin", "screenshot", "recording", "brightness", "flashlight", "wallpaper", "ringtone", "notification", "thumbnail", "download", "upload", "install", "uninstall", "update", "version", "license", "premium", "subscription", "password", "account", "profile", "settings", "reminder", "calendar", "schedule", "recharge", "cashback", "discount", "delivery", "refund", "payment", "wallet", "balance", "aadhaar", "transcription", "website", "domain", "hosting", "server", "agentic", "prompt", "token", "bitcoin", "crypto", "nifty", "sensex", "mutual");

    /* JADX WARN: Code duplicated, block: B:184:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:189:0x0310  */
    /* JADX WARN: Code duplicated, block: B:208:0x0367  */
    /* JADX WARN: Code duplicated, block: B:231:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:236:0x0413  */
    public static final void a(C5230jQ1 c5230jQ1, HashSet hashSet, C2650Zm0 c2650Zm0, C5230jQ1 c5230jQ2, C5230jQ1 c5230jQ3, C5230jQ1 c5230jQ4, LinkedHashSet linkedHashSet, String str, boolean z) {
        Integer numValueOf;
        Iterator it;
        int i;
        boolean z2;
        List listQ0;
        LinkedHashSet linkedHashSet2;
        ArrayList arrayList;
        Object next;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z3;
        int i6;
        Object next2;
        String str2;
        Object next3;
        Object next4;
        String str3;
        InterfaceC0139Bi0 interfaceC0139Bi0 = c2650Zm0;
        C5230jQ1 c5230jQ5 = c5230jQ2;
        c5230jQ3 = c5230jQ3;
        c5230jQ4 = c5230jQ4;
        LinkedHashSet linkedHashSet3 = linkedHashSet;
        int i7 = 2;
        int i8 = 1;
        int i9 = c5230jQ1.O;
        if (i9 >= 2000) {
            return;
        }
        c5230jQ1.O = i9 + 1;
        List list = C8451vS.a;
        Iterator it2 = C8451vS.k(str).iterator();
        while (it2.hasNext()) {
            String str4 = (String) it2.next();
            if (hashSet.add(str4)) {
                int i10 = 0;
                while (true) {
                    if (i10 >= str4.length()) {
                        numValueOf = Integer.valueOf(i8);
                        break;
                    }
                    char cCharAt = str4.charAt(i10);
                    if ('a' > cCharAt || cCharAt >= '{') {
                        int i11 = 0;
                        while (true) {
                            if (i11 >= str4.length()) {
                                numValueOf = Integer.valueOf(i7);
                                break;
                            }
                            char cCharAt2 = str4.charAt(i11);
                            if (2304 > cCharAt2 || cCharAt2 >= 2432) {
                                int i12 = 0;
                                while (true) {
                                    if (i12 >= str4.length()) {
                                        numValueOf = Integer.valueOf(i7);
                                        break;
                                    }
                                    char cCharAt3 = str4.charAt(i12);
                                    if (2432 > cCharAt3 || cCharAt3 >= 2560) {
                                        numValueOf = null;
                                        break;
                                    }
                                    i12 += i8;
                                }
                            } else {
                                i11 += i8;
                            }
                        }
                    } else {
                        i10 += i8;
                    }
                }
                if (numValueOf != null) {
                    int iIntValue = numValueOf.intValue();
                    if (str4.length() >= 3) {
                        Double d = (Double) interfaceC0139Bi0.k(str4);
                        if (d == null || d.doubleValue() <= -4.0d) {
                            c5230jQ3.O += i8;
                            if (z) {
                                c5230jQ4.O += i8;
                            }
                            linkedHashSet3.add(str4);
                            if (iIntValue == i8) {
                                List list2 = AbstractC9342yl1.a;
                                String lowerCase = AbstractC5868ln2.s0(str4).toString().toLowerCase(Locale.ROOT);
                                if (lowerCase.length() >= i7) {
                                    int i13 = 0;
                                    while (true) {
                                        if (i13 < lowerCase.length()) {
                                            char cCharAt4 = lowerCase.charAt(i13);
                                            if (((('a' > cCharAt4 || cCharAt4 >= '{') ? 0 : i8) ^ i8) == 0) {
                                                i13 += i8;
                                            }
                                        } else {
                                            int i14 = 0;
                                            while (true) {
                                                if (i14 < lowerCase.length()) {
                                                    if (AbstractC5868ln2.y("aeiouy", lowerCase.charAt(i14))) {
                                                        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
                                                        String str5 = (String) AbstractC9342yl1.f.get(lowerCase);
                                                        if (str5 != null) {
                                                            linkedHashSet4.add(str5);
                                                        }
                                                        ArrayList arrayList2 = new ArrayList();
                                                        int length = lowerCase.length() - 1;
                                                        String str6 = "aeiou";
                                                        if (length < 0) {
                                                            length = -1;
                                                            break;
                                                        }
                                                        while (true) {
                                                            int i15 = length - 1;
                                                            if (AbstractC5868ln2.y("aeiou", lowerCase.charAt(length))) {
                                                                break;
                                                            }
                                                            if (i15 < 0) {
                                                                length = -1;
                                                                break;
                                                            }
                                                            length = i15;
                                                        }
                                                        int i16 = 0;
                                                        for (int i17 = 0; i17 < lowerCase.length(); i17 += i8) {
                                                            if (AbstractC5868ln2.y("aeiou", lowerCase.charAt(i17))) {
                                                                i16 += i8;
                                                            }
                                                        }
                                                        int i18 = i16 == i8 ? i8 : 0;
                                                        it = it2;
                                                        String str7 = "";
                                                        int i19 = 0;
                                                        int i20 = 0;
                                                        int i21 = 0;
                                                        while (true) {
                                                            if (i20 >= lowerCase.length()) {
                                                                linkedHashSet2 = linkedHashSet4;
                                                                arrayList = arrayList2;
                                                                break;
                                                            }
                                                            int length2 = lowerCase.length() - i20;
                                                            char cCharAt5 = lowerCase.charAt(i20);
                                                            Iterator it3 = AbstractC9342yl1.e.iterator();
                                                            do {
                                                                if (!it3.hasNext()) {
                                                                    next = null;
                                                                    break;
                                                                }
                                                                next = it3.next();
                                                            } while (!lowerCase.startsWith((String) ((C7866tF2) next).O, i20));
                                                            C7866tF2 c7866tF2 = (C7866tF2) next;
                                                            if (lowerCase.startsWith("ai", i20)) {
                                                                if (length2 == 2 && i19 == 1) {
                                                                    arrayList2.add(new C9074xl1(2, AbstractC6820pM.i("ाई", "ाय", "ै", "य")));
                                                                } else {
                                                                    AbstractC9342yl1.c(i19 != 1 ? "ऐ" : "ै", arrayList2);
                                                                }
                                                                i20 += 2;
                                                                i21++;
                                                            } else {
                                                                int i22 = 1;
                                                                if (c7866tF2 != null) {
                                                                    AbstractC9342yl1.c((String) (i19 == 1 ? c7866tF2.P : c7866tF2.Q), arrayList2);
                                                                    i2 = 2;
                                                                    i20 += 2;
                                                                    i21++;
                                                                } else {
                                                                    i2 = 2;
                                                                    if (i19 == 1 && length2 == 2) {
                                                                        if (lowerCase.startsWith("ey", i20)) {
                                                                            AbstractC9342yl1.c("े", arrayList2);
                                                                            i20 += 2;
                                                                            i21++;
                                                                        } else {
                                                                            i22 = 1;
                                                                        }
                                                                    }
                                                                    if (i19 == i22 && length2 == 2) {
                                                                        if (lowerCase.startsWith("ie", i20)) {
                                                                            AbstractC9342yl1.c("ी", arrayList2);
                                                                            i20 += 2;
                                                                        } else {
                                                                            i3 = 1;
                                                                        }
                                                                        i21++;
                                                                    } else {
                                                                        i3 = i22;
                                                                    }
                                                                    if (cCharAt5 == 'y' && i19 == i3 && length2 == i3) {
                                                                        AbstractC9342yl1.c("ी", arrayList2);
                                                                        i20 += i3;
                                                                        i21++;
                                                                    } else {
                                                                        boolean zY = AbstractC5868ln2.y(str6, cCharAt5);
                                                                        List list3 = AbstractC9342yl1.a;
                                                                        String str8 = str6;
                                                                        if (zY) {
                                                                            boolean z4 = length2 == 1;
                                                                            boolean z5 = i19 == 1;
                                                                            LinkedHashSet linkedHashSet5 = linkedHashSet4;
                                                                            boolean z6 = i21 == 0;
                                                                            if (cCharAt5 == 'a') {
                                                                                if (!z5) {
                                                                                    arrayList2.add(new C9074xl1(1, AbstractC6820pM.i("अ", "आ")));
                                                                                } else if (z4) {
                                                                                    arrayList2.add(new C9074xl1(3, AbstractC6820pM.i("ा", "")));
                                                                                } else if (i18 != 0) {
                                                                                    int i23 = i20 + 1;
                                                                                    Iterator it4 = list3.iterator();
                                                                                    do {
                                                                                        if (!it4.hasNext()) {
                                                                                            next2 = null;
                                                                                            break;
                                                                                        }
                                                                                        next2 = it4.next();
                                                                                    } while (!lowerCase.startsWith((String) ((C5911ly1) next2).O, i23));
                                                                                    C5911ly1 c5911ly1 = (C5911ly1) next2;
                                                                                    if (c5911ly1 == null || (str2 = (String) c5911ly1.O) == null || str2.length() + i23 != lowerCase.length() || str2.equals("y") || str2.equals("sh")) {
                                                                                        List listI = AbstractC6820pM.i("", "ा");
                                                                                        if (!z6 || i20 == length) {
                                                                                            i6 = 1;
                                                                                        } else {
                                                                                            i6 = 2;
                                                                                        }
                                                                                        arrayList2.add(new C9074xl1(i6, listI));
                                                                                    } else {
                                                                                        arrayList2.add(new C9074xl1(1, AbstractC6820pM.i("ा", "")));
                                                                                    }
                                                                                } else {
                                                                                    List listI2 = AbstractC6820pM.i("", "ा");
                                                                                    if (z6) {
                                                                                        i6 = 1;
                                                                                    } else {
                                                                                        i6 = 1;
                                                                                    }
                                                                                    arrayList2.add(new C9074xl1(i6, listI2));
                                                                                }
                                                                                i5 = 1;
                                                                            } else {
                                                                                if (cCharAt5 == 'i') {
                                                                                    if (!z5) {
                                                                                        arrayList2.add(new C9074xl1(3, AbstractC6820pM.i("इ", "ई")));
                                                                                        i5 = 1;
                                                                                    } else if (z4) {
                                                                                        i4 = 2;
                                                                                        arrayList2.add(new C9074xl1(2, AbstractC6820pM.i("ी", "ि")));
                                                                                    } else {
                                                                                        i4 = 2;
                                                                                        if (length2 == 3) {
                                                                                            z3 = false;
                                                                                            if (AbstractC8011tn2.l(lowerCase, "sh", false)) {
                                                                                                arrayList2.add(new C9074xl1(2, AbstractC6820pM.i("ी", "ि")));
                                                                                            }
                                                                                            i5 = 1;
                                                                                        } else {
                                                                                            z3 = false;
                                                                                        }
                                                                                        if (length2 == 2 && AbstractC8011tn2.l(lowerCase, "m", z3)) {
                                                                                            arrayList2.add(new C9074xl1(2, AbstractC6820pM.i("ी", "ि")));
                                                                                        } else {
                                                                                            arrayList2.add(new C9074xl1(2, AbstractC6820pM.i("ि", "ी")));
                                                                                        }
                                                                                        i5 = 1;
                                                                                    }
                                                                                    i20 += i5;
                                                                                    i21++;
                                                                                    if (cCharAt5 != 'i' && i20 < lowerCase.length()) {
                                                                                        if (lowerCase.charAt(i20) == 'a') {
                                                                                            AbstractC9342yl1.c("य", arrayList2);
                                                                                            str7 = "y";
                                                                                            i19 = 1;
                                                                                        }
                                                                                        str6 = str8;
                                                                                        linkedHashSet4 = linkedHashSet5;
                                                                                    }
                                                                                    str6 = str8;
                                                                                    linkedHashSet4 = linkedHashSet5;
                                                                                } else {
                                                                                    i4 = 2;
                                                                                    if (cCharAt5 == 'u') {
                                                                                        if (!z5) {
                                                                                            arrayList2.add(new C9074xl1(3, AbstractC6820pM.i("उ", "ऊ")));
                                                                                        } else if (z4) {
                                                                                            arrayList2.add(new C9074xl1(3, AbstractC6820pM.i("ू", "ु")));
                                                                                        } else {
                                                                                            arrayList2.add(new C9074xl1(3, AbstractC6820pM.i("ु", "ू")));
                                                                                        }
                                                                                    } else if (cCharAt5 == 'e') {
                                                                                        AbstractC9342yl1.c(z5 ? "े" : "ए", arrayList2);
                                                                                    } else {
                                                                                        AbstractC9342yl1.c(z5 ? "ो" : "ओ", arrayList2);
                                                                                    }
                                                                                }
                                                                                i5 = 1;
                                                                                i20 += i5;
                                                                                i21++;
                                                                                i19 = cCharAt5 != 'i' ? i4 : i4;
                                                                                str6 = str8;
                                                                                linkedHashSet4 = linkedHashSet5;
                                                                            }
                                                                            i4 = 2;
                                                                            i20 += i5;
                                                                            i21++;
                                                                            if (cCharAt5 != 'i') {
                                                                            }
                                                                            str6 = str8;
                                                                            linkedHashSet4 = linkedHashSet5;
                                                                        } else {
                                                                            linkedHashSet2 = linkedHashSet4;
                                                                            if (cCharAt5 != 'c' || lowerCase.startsWith("ch", i20) || lowerCase.startsWith("ck", i20)) {
                                                                                String str9 = str7;
                                                                                Iterator it5 = list3.iterator();
                                                                                do {
                                                                                    if (!it5.hasNext()) {
                                                                                        next3 = null;
                                                                                        break;
                                                                                    }
                                                                                    next3 = it5.next();
                                                                                } while (!lowerCase.startsWith((String) ((C5911ly1) next3).O, i20));
                                                                                C5911ly1 c5911ly2 = (C5911ly1) next3;
                                                                                if (c5911ly2 != null) {
                                                                                    String str10 = (String) c5911ly2.O;
                                                                                    int length3 = str10.length() + i20;
                                                                                    Iterator it6 = list3.iterator();
                                                                                    while (true) {
                                                                                        if (!it6.hasNext()) {
                                                                                            next4 = null;
                                                                                            break;
                                                                                        }
                                                                                        next4 = it6.next();
                                                                                        C5911ly1 c5911ly3 = (C5911ly1) next4;
                                                                                        if (length3 < lowerCase.length() && lowerCase.startsWith((String) c5911ly3.O, length3)) {
                                                                                            break;
                                                                                        }
                                                                                    }
                                                                                    C5911ly1 c5911ly4 = (C5911ly1) next4;
                                                                                    if (c5911ly4 == null || (str3 = (String) c5911ly4.O) == null || (str3.equals("y") && length3 == lowerCase.length() - 1)) {
                                                                                        str3 = null;
                                                                                    }
                                                                                    if (i19 == 0 || !((str10.equals("n") && AbstractC6552oM.B(AbstractC9342yl1.b, str3)) || (str10.equals("m") && AbstractC6552oM.B(AbstractC9342yl1.c, str3)))) {
                                                                                        AbstractC9342yl1.b(arrayList2, i19, str9, str10, i21 == 0);
                                                                                        List list4 = (List) c5911ly2.P;
                                                                                        if (str10.equals("n") && i19 == 0) {
                                                                                            AbstractC9342yl1.c((String) list4.get(0), arrayList2);
                                                                                        } else {
                                                                                            arrayList2.add(new C9074xl1(str10.equals("sh") ? 2 : str10.equals("dh") ? 5 : 4, list4));
                                                                                        }
                                                                                        str7 = str10;
                                                                                        i20 = length3;
                                                                                        str6 = str8;
                                                                                        linkedHashSet4 = linkedHashSet2;
                                                                                        i19 = 1;
                                                                                    } else if (i19 != 1) {
                                                                                        AbstractC9342yl1.c("ं", arrayList2);
                                                                                        i20++;
                                                                                        str7 = str9;
                                                                                        str6 = str8;
                                                                                        linkedHashSet4 = linkedHashSet2;
                                                                                    }
                                                                                }
                                                                                arrayList = null;
                                                                                break;
                                                                            }
                                                                            i20++;
                                                                            boolean z7 = i20 < lowerCase.length() && AbstractC5868ln2.y("eiy", lowerCase.charAt(i20));
                                                                            AbstractC9342yl1.b(arrayList2, i19, str7, z7 ? "s" : "k", i21 == 0);
                                                                            AbstractC9342yl1.c(z7 ? "स" : "क", arrayList2);
                                                                            str7 = z7 ? "s" : "k";
                                                                            str6 = str8;
                                                                            linkedHashSet4 = linkedHashSet2;
                                                                            i19 = 1;
                                                                        }
                                                                    }
                                                                }
                                                                i19 = i2;
                                                            }
                                                            i19 = 2;
                                                        }
                                                        if (arrayList != null) {
                                                            int[] iArr = new int[arrayList.size()];
                                                            LinkedHashSet linkedHashSet6 = linkedHashSet2;
                                                            linkedHashSet6.add(AbstractC9342yl1.a(arrayList, iArr));
                                                            ArrayList arrayList3 = new ArrayList();
                                                            int size = arrayList.size();
                                                            for (int i24 = 0; i24 < size; i24++) {
                                                                int size2 = ((C9074xl1) arrayList.get(i24)).a.size();
                                                                for (int i25 = 1; i25 < size2; i25++) {
                                                                    arrayList3.add(new C7866tF2(Integer.valueOf(((C9074xl1) arrayList.get(i24)).b), Integer.valueOf(i24), Integer.valueOf(i25)));
                                                                }
                                                            }
                                                            if (arrayList3.size() > 1) {
                                                                AbstractC7891tM.t(arrayList3, new C6793pF0(27));
                                                            }
                                                            Iterator it7 = arrayList3.iterator();
                                                            while (true) {
                                                                if (!it7.hasNext()) {
                                                                    ArrayList arrayList4 = new ArrayList();
                                                                    int size3 = arrayList3.size();
                                                                    int i26 = 0;
                                                                    while (i26 < size3) {
                                                                        int i27 = i26 + 1;
                                                                        int size4 = arrayList3.size();
                                                                        for (int i28 = i27; i28 < size4; i28++) {
                                                                            if (((Number) ((C7866tF2) arrayList3.get(i26)).P).intValue() != ((Number) ((C7866tF2) arrayList3.get(i28)).P).intValue()) {
                                                                                arrayList4.add(new C5911ly1(Integer.valueOf(((Number) ((C7866tF2) arrayList3.get(i28)).O).intValue() + ((Number) ((C7866tF2) arrayList3.get(i26)).O).intValue()), new C5911ly1(Integer.valueOf(i26), Integer.valueOf(i28))));
                                                                            }
                                                                        }
                                                                        i26 = i27;
                                                                    }
                                                                    if (arrayList4.size() > 1) {
                                                                        AbstractC7891tM.t(arrayList4, new C6793pF0(28));
                                                                    }
                                                                    Iterator it8 = arrayList4.iterator();
                                                                    while (it8.hasNext()) {
                                                                        C5911ly1 c5911ly5 = (C5911ly1) ((C5911ly1) it8.next()).P;
                                                                        if (linkedHashSet6.size() >= 48) {
                                                                            break;
                                                                        }
                                                                        C7866tF2 c7866tF3 = (C7866tF2) arrayList3.get(((Number) c5911ly5.O).intValue());
                                                                        C7866tF2 c7866tF4 = (C7866tF2) arrayList3.get(((Number) c5911ly5.P).intValue());
                                                                        Number number = (Number) c7866tF3.P;
                                                                        iArr[number.intValue()] = ((Number) c7866tF3.Q).intValue();
                                                                        Number number2 = (Number) c7866tF4.P;
                                                                        iArr[number2.intValue()] = ((Number) c7866tF4.Q).intValue();
                                                                        linkedHashSet6.add(AbstractC9342yl1.a(arrayList, iArr));
                                                                        iArr[number.intValue()] = 0;
                                                                        iArr[number2.intValue()] = 0;
                                                                    }
                                                                    z2 = false;
                                                                    listQ0 = AbstractC6552oM.q0(linkedHashSet6);
                                                                    i = 2;
                                                                    break;
                                                                }
                                                                C7866tF2 c7866tF5 = (C7866tF2) it7.next();
                                                                int iIntValue2 = ((Number) c7866tF5.P).intValue();
                                                                int iIntValue3 = ((Number) c7866tF5.Q).intValue();
                                                                if (linkedHashSet6.size() >= 48) {
                                                                    listQ0 = AbstractC6552oM.q0(linkedHashSet6);
                                                                } else {
                                                                    iArr[iIntValue2] = iIntValue3;
                                                                    linkedHashSet6.add(AbstractC9342yl1.a(arrayList, iArr));
                                                                    iArr[iIntValue2] = 0;
                                                                }
                                                            }
                                                        } else {
                                                            listQ0 = AbstractC6552oM.q0(linkedHashSet2);
                                                        }
                                                        i = 2;
                                                        z2 = false;
                                                        break;
                                                    }
                                                    i14 += i8;
                                                    i7 = i7;
                                                    it2 = it2;
                                                }
                                            }
                                        }
                                        it = it2;
                                        i = i7;
                                        z2 = false;
                                        listQ0 = Q50.O;
                                    }
                                } else {
                                    it = it2;
                                    i = i7;
                                    z2 = false;
                                    listQ0 = Q50.O;
                                }
                                ArrayList arrayList5 = new ArrayList();
                                for (Object obj : listQ0) {
                                    Double d2 = (Double) c2650Zm0.k((String) obj);
                                    if (!((d2 == null || d2.doubleValue() <= -4.0d) ? z2 : true)) {
                                        arrayList5.add(obj);
                                    }
                                }
                                ArrayList arrayList6 = new ArrayList();
                                for (Object obj2 : arrayList5) {
                                    if (c2650Zm0.k((String) obj2) != null) {
                                        arrayList6.add(obj2);
                                    }
                                }
                                List listK0 = AbstractC6552oM.k0(arrayList6, new G30(c2650Zm0, 7));
                                if (z) {
                                    listK0 = AbstractC6552oM.C(AbstractC6552oM.c0(arrayList5, listK0));
                                }
                                linkedHashSet3 = linkedHashSet;
                                linkedHashSet3.addAll(AbstractC6552oM.l0(listK0, 4));
                                i7 = i;
                                interfaceC0139Bi0 = c2650Zm0;
                                i8 = 1;
                                it2 = it;
                            }
                            linkedHashSet3 = linkedHashSet3;
                            c5230jQ5 = c5230jQ2;
                        } else {
                            c5230jQ5.O += i8;
                        }
                    }
                }
            }
            linkedHashSet3 = linkedHashSet3;
            c5230jQ5 = c5230jQ2;
        }
    }

    public static E40 b(List list, List list2, C2650Zm0 c2650Zm0) {
        if (!list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (!AbstractC8011tn2.o((String) it.next())) {
                    ArrayList arrayListC0 = AbstractC6552oM.c0(list, a);
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    HashSet hashSet = new HashSet();
                    C5230jQ1 c5230jQ1 = new C5230jQ1();
                    C5230jQ1 c5230jQ2 = new C5230jQ1();
                    C5230jQ1 c5230jQ3 = new C5230jQ1();
                    C5230jQ1 c5230jQ4 = new C5230jQ1();
                    Iterator it2 = arrayListC0.iterator();
                    while (it2.hasNext()) {
                        a(c5230jQ1, hashSet, c2650Zm0, c5230jQ3, c5230jQ2, c5230jQ4, linkedHashSet, (String) it2.next(), false);
                        c5230jQ4 = c5230jQ4;
                    }
                    C5230jQ1 c5230jQ5 = c5230jQ4;
                    Iterator it3 = list2.iterator();
                    while (it3.hasNext()) {
                        a(c5230jQ1, hashSet, c2650Zm0, c5230jQ3, c5230jQ2, c5230jQ5, linkedHashSet, (String) it3.next(), true);
                    }
                    int i = c5230jQ1.O;
                    int i2 = c5230jQ2.O;
                    int i3 = c5230jQ3.O;
                    int i4 = c5230jQ5.O;
                    E40 e40 = new E40(linkedHashSet, i, i2, i3, i4);
                    if (i4 > 0) {
                        return e40;
                    }
                    return null;
                }
            }
        }
        return null;
    }
}
