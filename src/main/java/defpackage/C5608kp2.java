package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.SystemClock;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: kp2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5608kp2 {
    public static final C5608kp2 a = new C5608kp2();
    public static final C3639dU b = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));

    public static final String d(C3816e8 c3816e8, ST2 st2, List list, String str, String str2, String str3) {
        C5911ly1 c5911ly1 = new C5911ly1("chat", st2.a);
        Set set = AbstractC1620Po2.a;
        return c3816e8.a("supportAsk", c5911ly1, new C5911ly1("thread", list.isEmpty() ? "-" : AbstractC6552oM.Q(list, "\n", null, null, new C2891ag0(str, 7, str2), 30)), new C5911ly1("message", AbstractC5868ln2.s0(st2.b).toString()), new C5911ly1("seen", str3));
    }

    /* JADX WARN: Code duplicated, block: B:201:0x038a  */
    /* JADX WARN: Code duplicated, block: B:204:0x039d  */
    /* JADX WARN: Code duplicated, block: B:272:0x03a9 A[SYNTHETIC] */
    public static final O63 e(String str, String str2, String str3, String str4, AbstractC9604zk abstractC9604zk) {
        int i;
        Object c0997Jo2;
        boolean z;
        CharSequence charSequence;
        int i2;
        char cCharAt;
        Set set = AbstractC1620Po2.a;
        if (abstractC9604zk.equals(C9068xk.a)) {
            return new C1308Mo2(EnumC0893Io2.OFFLINE);
        }
        if (abstractC9604zk.equals(C8800wk.a)) {
            return new C1308Mo2(EnumC0893Io2.NO_MODEL);
        }
        if (abstractC9604zk.equals(C9068xk.b)) {
            return new C1308Mo2(EnumC0893Io2.TIMEOUT);
        }
        if (abstractC9604zk instanceof C8532vk) {
            return new C1308Mo2(EnumC0893Io2.FAILED);
        }
        if (!(abstractC9604zk instanceof C9336yk)) {
            throw new C6288nN();
        }
        String str5 = ((C9336yk) abstractC9604zk).a;
        String string = str5 != null ? AbstractC5868ln2.s0(str5).toString() : null;
        if (string == null) {
            string = "";
        }
        int length = string.length();
        C1205Lo2 c1205Lo2 = C1205Lo2.b;
        int i3 = 2;
        if (length != 0) {
            String strReplace = AbstractC8011tn2.r(string, "\r\n", "\n", false).replace('\r', '\n');
            if (!AbstractC8011tn2.o(strReplace)) {
                List listD0 = AbstractC5868ln2.d0(strReplace, new char[]{'\n'}, 0, 6);
                int size = 0;
                String strA = "";
                String strA2 = null;
                String string2 = null;
                String strA3 = null;
                loop8: while (true) {
                    if (size >= listD0.size()) {
                        if (strA2 != null) {
                            String strB = AbstractC1620Po2.b(strA2);
                            String strP0 = AbstractC5868ln2.p0(200, AbstractC5868ln2.s0(strA.replace('\n', ' ')).toString());
                            if (!strB.equals("personal")) {
                                if (string2 != null) {
                                    if (!(!AbstractC8011tn2.o(string2))) {
                                        string2 = null;
                                    }
                                    if (string2 != null) {
                                        if (strB.equals("license")) {
                                            i = 6;
                                        } else {
                                            int[] iArrD = AbstractC0094Ax.D(8);
                                            int length2 = iArrD.length;
                                            int i4 = 0;
                                            while (true) {
                                                if (i4 >= length2) {
                                                    i = 0;
                                                    break;
                                                }
                                                i = iArrD[i4];
                                                if (AbstractC9355yo2.a(i).equals(strB)) {
                                                    break;
                                                }
                                                i4++;
                                            }
                                            if (i == 0) {
                                                i = 8;
                                            }
                                        }
                                        if (strA3 == null) {
                                            strA3 = "";
                                        }
                                        c0997Jo2 = new C0997Jo2(i, strP0, string2, !AbstractC1620Po2.d.contains(AbstractC1620Po2.b(strA3)));
                                        break;
                                    }
                                    break;
                                }
                                break;
                            }
                            c0997Jo2 = new C1101Ko2(strP0);
                            break;
                        }
                        break;
                    }
                    C3736dq0 c3736dq0C = AbstractC1620Po2.c((String) listD0.get(size));
                    if (c3736dq0C != null) {
                        int iC = AbstractC0094Ax.C(c3736dq0C.a);
                        String str6 = c3736dq0C.b;
                        if (iC == 0) {
                            strA2 = AbstractC1620Po2.a(str6);
                        } else if (iC == 1) {
                            strA3 = AbstractC1620Po2.a(str6);
                        } else if (iC == i3) {
                            strA = AbstractC1620Po2.a(str6);
                        } else if (iC != 3) {
                            continue;
                        } else {
                            List listSubList = listD0.subList(size + 1, listD0.size());
                            if (!(listSubList instanceof Collection) || !listSubList.isEmpty()) {
                                Iterator it = listSubList.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        C3736dq0 c3736dq0C2 = AbstractC1620Po2.c((String) it.next());
                                        int i5 = c3736dq0C2 != null ? c3736dq0C2.a : 0;
                                        if (i5 == 0 || i5 == 3) {
                                        }
                                    }
                                }
                            }
                            ArrayList arrayList = new ArrayList(listSubList.size() + 1);
                            if (!AbstractC8011tn2.o(str6)) {
                                arrayList.add(str6);
                            }
                            arrayList.addAll(listSubList);
                            while ((!arrayList.isEmpty()) && (AbstractC8011tn2.o((CharSequence) AbstractC6552oM.R(arrayList)) || AbstractC1620Po2.d((String) AbstractC6552oM.R(arrayList)))) {
                                NK.k(arrayList, 1);
                            }
                            while ((!arrayList.isEmpty()) && (AbstractC8011tn2.o((CharSequence) AbstractC6552oM.I(arrayList)) || AbstractC1620Po2.d((String) AbstractC6552oM.I(arrayList)))) {
                                arrayList.remove(0);
                            }
                            string2 = AbstractC5868ln2.s0(AbstractC6552oM.Q(arrayList, "\n", null, null, null, 62)).toString();
                            size = listD0.size();
                        }
                    }
                    size++;
                    i3 = 2;
                    c0997Jo2 = c1205Lo2;
                    break;
                }
            }
            c0997Jo2 = c1205Lo2;
            break;
        }
        c0997Jo2 = null;
        EnumC0893Io2 enumC0893Io2 = EnumC0893Io2.EMPTY;
        if (c0997Jo2 == null) {
            return new C1308Mo2(enumC0893Io2);
        }
        boolean zEquals = c0997Jo2.equals(c1205Lo2);
        EnumC0893Io2 enumC0893Io3 = EnumC0893Io2.REFUSED;
        if (zEquals) {
            if (!AbstractC0666Gk.d(string)) {
                enumC0893Io3 = EnumC0893Io2.UNREADABLE;
            }
            return new C1308Mo2(enumC0893Io3);
        }
        if (c0997Jo2 instanceof C1101Ko2) {
            return new C1516Oo2(((C1101Ko2) c0997Jo2).b);
        }
        if (!(c0997Jo2 instanceof C0997Jo2)) {
            throw new C6288nN();
        }
        Set set2 = AbstractC0666Gk.a;
        C0997Jo2 c0997Jo3 = (C0997Jo2) c0997Jo2;
        String str7 = c0997Jo3.e;
        String strB2 = AbstractC0666Gk.b(str7, 1200, false);
        String strG = strB2 != null ? AbstractC1620Po2.g(strB2, str3, str4) : null;
        String str8 = strG != null ? strG : "";
        if (AbstractC0666Gk.d(str7)) {
            return new C1308Mo2(enumC0893Io3);
        }
        if (str8.length() == 0) {
            return new C1308Mo2(enumC0893Io2);
        }
        String strG2 = NK.g(str, "\n", str2);
        LQ1 lq1 = C0978Jk.a;
        if (!C0978Jk.b(AbstractC1620Po2.f(str8), strG2)) {
            Locale locale = Locale.ROOT;
            String strF = AbstractC1620Po2.f(strG2.toLowerCase(locale));
            String lowerCase = str8.toLowerCase(locale);
            char[] cArr = AbstractC1620Po2.h;
            for (String str9 : AbstractC5868ln2.d0(lowerCase, Arrays.copyOf(cArr, cArr.length), 0, 6)) {
                int length3 = str9.length() - 1;
                int i6 = 0;
                boolean z2 = false;
                while (i6 <= length3) {
                    boolean zContains = AbstractC1620Po2.i.contains(Character.valueOf(str9.charAt(!z2 ? i6 : length3)));
                    if (z2) {
                        if (!zContains) {
                            break;
                        }
                        length3--;
                    } else if (zContains) {
                        i6++;
                    } else {
                        z2 = true;
                    }
                }
                String string3 = str9.subSequence(i6, length3 + 1).toString();
                if (string3.length() != 0) {
                    List list = AbstractC1620Po2.g;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it2 = list.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z = false;
                                break;
                            }
                            if (AbstractC8011tn2.u(string3, (String) it2.next(), false)) {
                                z = true;
                                break;
                            }
                        }
                    } else {
                        z = false;
                        break;
                    }
                    String strV0 = AbstractC5868ln2.v0(AbstractC1620Po2.f(string3), '/');
                    if (strV0.length() != 0) {
                        if (!z) {
                            String strL0 = AbstractC5868ln2.l0(strV0, '/', strV0);
                            String strL1 = AbstractC5868ln2.l0(strL0, '?', strL0);
                            String strL2 = AbstractC5868ln2.l0(strL1, '#', strL1);
                            List listD1 = AbstractC5868ln2.d0(AbstractC5868ln2.l0(strL2, ':', strL2), new char[]{'.'}, 0, 6);
                            if (listD1.size() >= 2) {
                                if (!listD1.isEmpty()) {
                                    Iterator it3 = listD1.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            String str10 = (String) it3.next();
                                            if (str10.length() != 0) {
                                                int i7 = 0;
                                                while (true) {
                                                    if (i7 < str10.length()) {
                                                        char cCharAt2 = str10.charAt(i7);
                                                        if (('a' <= cCharAt2 && cCharAt2 < '{') || (('0' <= cCharAt2 && cCharAt2 < ':') || cCharAt2 == '-')) {
                                                            i7++;
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (!AbstractC1620Po2.j.contains(AbstractC6552oM.R(listD1))) {
                                            charSequence = (CharSequence) listD1.get(listD1.size() - 2);
                                            i2 = 0;
                                            while (true) {
                                                if (i2 < charSequence.length()) {
                                                    cCharAt = charSequence.charAt(i2);
                                                    if ('a' <= cCharAt) {
                                                    }
                                                    i2++;
                                                }
                                            }
                                        }
                                    }
                                } else if (!AbstractC1620Po2.j.contains(AbstractC6552oM.R(listD1))) {
                                    charSequence = (CharSequence) listD1.get(listD1.size() - 2);
                                    i2 = 0;
                                    while (true) {
                                        if (i2 < charSequence.length()) {
                                            cCharAt = charSequence.charAt(i2);
                                            if ('a' <= cCharAt || cCharAt >= '{') {
                                                i2++;
                                            }
                                        }
                                    }
                                }
                            }
                            int iK = AbstractC5868ln2.K(strV0, '@', 0, false, 6);
                            if (iK > 0 && iK < strV0.length() - 1) {
                                String strSubstring = strV0.substring(0, iK);
                                int i8 = 0;
                                while (true) {
                                    if (i8 >= strSubstring.length()) {
                                        continue;
                                    } else if (Character.isLetterOrDigit(strSubstring.charAt(i8))) {
                                        String strSubstring2 = strV0.substring(iK + 1);
                                        int i9 = 0;
                                        while (true) {
                                            if (i9 >= strSubstring2.length()) {
                                                continue;
                                            } else if (!Character.isLetter(strSubstring2.charAt(i9))) {
                                                i9++;
                                            }
                                        }
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                        }
                        if (!AbstractC5868ln2.x(strF, strV0, false)) {
                        }
                    } else {
                        continue;
                    }
                }
            }
            return new C1412No2(c0997Jo3.b, str8, c0997Jo3.d, c0997Jo3.c);
        }
        return new C1308Mo2(EnumC0893Io2.UNSAFE);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public final Object a(YJ1 yj1, String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        C3467cp2 c3467cp2;
        WX wx;
        XD0 xd0;
        if (interfaceC4174fU instanceof C3467cp2) {
            c3467cp2 = (C3467cp2) interfaceC4174fU;
            int i = c3467cp2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3467cp2.V = i - Integer.MIN_VALUE;
            } else {
                c3467cp2 = new C3467cp2(this, interfaceC4174fU);
            }
        } else {
            c3467cp2 = new C3467cp2(this, interfaceC4174fU);
        }
        Object obj = c3467cp2.T;
        XU xu = XU.O;
        int i2 = c3467cp2.V;
        if (i2 == 0) {
            Gg3.i(obj);
            XD0 xd0A = AbstractC7981tg3.a();
            WX wxC = AbstractC5030if3.c(b, null, new C4002ep2(yj1, str, str2, xd0A, null), 3);
            C3734dp2 c3734dp2 = new C3734dp2(wxC, null);
            c3467cp2.R = xd0A;
            c3467cp2.S = wxC;
            c3467cp2.V = 1;
            Object objQ = AbstractC6885pb3.q(20000L, c3734dp2, c3467cp2);
            if (objQ == xu) {
                return xu;
            }
            wx = wxC;
            xd0 = xd0A;
            obj = objQ;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx = c3467cp2.S;
            xd0 = c3467cp2.R;
            Gg3.i(obj);
        }
        C2537Yk c2537Yk = (C2537Yk) obj;
        if (c2537Yk != null) {
            DR0 dr0 = (DR0) c2537Yk.a;
            return dr0 == null ? new C9520zR0("exception") : dr0;
        }
        xd0.g(null);
        wx.g(null);
        return new C9520zR0("deadline");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object b(C4084f8 c4084f8, String str, String str2, String str3, long j, InterfaceC4174fU interfaceC4174fU) {
        C4270fp2 c4270fp2;
        int i;
        WX wxC;
        XD0 xd0;
        Object c8532vk;
        if (interfaceC4174fU instanceof C4270fp2) {
            c4270fp2 = (C4270fp2) interfaceC4174fU;
            int i2 = c4270fp2.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4270fp2.V = i2 - Integer.MIN_VALUE;
            } else {
                c4270fp2 = new C4270fp2(this, interfaceC4174fU);
            }
        } else {
            c4270fp2 = new C4270fp2(this, interfaceC4174fU);
        }
        Object obj = c4270fp2.T;
        XU xu = XU.O;
        int i3 = c4270fp2.V;
        if (i3 == 0) {
            Gg3.i(obj);
            C5412k6 c5412k6 = c4084f8.a;
            JSONArray jSONArrayPut = new JSONArray().put(new JSONObject().put("role", "system").put("content", str)).put(str3 == null ? AbstractC0094Ax.A("role", "user", "content", str2) : AbstractC0094Ax.p("role", "user").put("content", new JSONArray().put(new JSONObject().put("type", "text").put("text", str2)).put(AbstractC0094Ax.p("type", "image_url").put("image_url", new JSONObject().put("url", "data:image/jpeg;base64,".concat(str3))))));
            C0675Gm0 c0675Gm0 = C0675Gm0.Q;
            String str4 = c5412k6.c;
            int[] iArrD = AbstractC0094Ax.D(2);
            int length = iArrD.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    i = 0;
                    break;
                }
                i = iArrD[i4];
                if (PU1.a(i).equals(c5412k6.m)) {
                    break;
                }
                i4++;
            }
            if (i == 0) {
                i = 1;
            }
            String str5 = c5412k6.c;
            X7 x7M = C0675Gm0.M(c0675Gm0, c4084f8, str4, 4, true, i, AbstractC8011tn2.l(str5, ":free", false) || str5.equals("openrouter/free"), 0L, C0653Gg2.q0, 64);
            XD0 xd0A = AbstractC7981tg3.a();
            wxC = AbstractC5030if3.c(b, null, new C4806hp2(x7M, jSONArrayPut, xd0A, null), 3);
            C4538gp2 c4538gp2 = new C4538gp2(wxC, null);
            c4270fp2.R = xd0A;
            c4270fp2.S = wxC;
            c4270fp2.V = 1;
            Object objQ = AbstractC6885pb3.q(j, c4538gp2, c4270fp2);
            if (objQ == xu) {
                return xu;
            }
            obj = objQ;
            xd0 = xd0A;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wxC = c4270fp2.S;
            xd0 = c4270fp2.R;
            Gg3.i(obj);
        }
        C2537Yk c2537Yk = (C2537Yk) obj;
        if (c2537Yk == null) {
            xd0.g(null);
            wxC.g(null);
            return C9068xk.b;
        }
        S7 s7 = (S7) c2537Yk.a;
        if (s7 == null) {
            return new C8532vk("exception");
        }
        if (s7 instanceof R7) {
            R7 r7 = (R7) s7;
            if (AbstractC2894ag3.b(r7.c, "length")) {
                return new C8532vk("cut");
            }
            c8532vk = new C9336yk(r7.a);
        } else {
            if (s7 instanceof P7) {
                return new C8532vk("aborted");
            }
            if (!(s7 instanceof Q7)) {
                throw new C6288nN();
            }
            c8532vk = new C8532vk(((Q7) s7).a.name());
        }
        return c8532vk;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:112:0x040e A[LOOP:2: B:110:0x0408->B:112:0x040e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:116:0x0427  */
    /* JADX WARN: Code duplicated, block: B:122:0x0445  */
    /* JADX WARN: Code duplicated, block: B:124:0x0457  */
    /* JADX WARN: Code duplicated, block: B:131:0x04c7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:132:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:135:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:137:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:139:0x0545 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:140:0x0546  */
    /* JADX WARN: Code duplicated, block: B:143:0x0565  */
    /* JADX WARN: Code duplicated, block: B:145:0x056c  */
    /* JADX WARN: Code duplicated, block: B:147:0x0572  */
    /* JADX WARN: Code duplicated, block: B:148:0x0575  */
    /* JADX WARN: Code duplicated, block: B:150:0x0579  */
    /* JADX WARN: Code duplicated, block: B:153:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:155:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:156:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:158:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:161:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:164:0x0614  */
    /* JADX WARN: Code duplicated, block: B:165:0x0634  */
    /* JADX WARN: Code duplicated, block: B:169:0x0676  */
    /* JADX WARN: Code duplicated, block: B:171:0x0688  */
    /* JADX WARN: Code duplicated, block: B:172:0x068a  */
    /* JADX WARN: Code duplicated, block: B:174:0x068d  */
    /* JADX WARN: Code duplicated, block: B:179:0x06a8 A[LOOP:1: B:177:0x06a2->B:179:0x06a8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:183:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:185:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:188:0x070a  */
    /* JADX WARN: Code duplicated, block: B:190:0x077b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:191:0x077c  */
    /* JADX WARN: Code duplicated, block: B:194:0x0792  */
    /* JADX WARN: Code duplicated, block: B:195:0x0796  */
    /* JADX WARN: Code duplicated, block: B:197:0x0799  */
    /* JADX WARN: Code duplicated, block: B:198:0x079c  */
    /* JADX WARN: Code duplicated, block: B:200:0x079f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:206:0x07b7  */
    /* JADX WARN: Code duplicated, block: B:208:0x07e3  */
    /* JADX WARN: Code duplicated, block: B:210:0x07e7  */
    /* JADX WARN: Code duplicated, block: B:212:0x07fc  */
    /* JADX WARN: Code duplicated, block: B:214:0x0800  */
    /* JADX WARN: Code duplicated, block: B:216:0x0806  */
    /* JADX WARN: Code duplicated, block: B:217:0x0809  */
    /* JADX WARN: Code duplicated, block: B:219:0x080c  */
    /* JADX WARN: Code duplicated, block: B:222:0x081b  */
    /* JADX WARN: Code duplicated, block: B:224:0x0820  */
    /* JADX WARN: Code duplicated, block: B:227:0x0874  */
    /* JADX WARN: Code duplicated, block: B:228:0x0899  */
    /* JADX WARN: Code duplicated, block: B:231:0x08e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:232:0x08e5  */
    /* JADX WARN: Code duplicated, block: B:235:0x08f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:236:0x08f9  */
    /* JADX WARN: Code duplicated, block: B:237:0x0900  */
    /* JADX WARN: Code duplicated, block: B:239:0x0905  */
    /* JADX WARN: Code duplicated, block: B:242:0x094e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:243:0x094f  */
    /* JADX WARN: Code duplicated, block: B:246:0x0968  */
    /* JADX WARN: Code duplicated, block: B:247:0x098e  */
    /* JADX WARN: Code duplicated, block: B:249:0x0992  */
    /* JADX WARN: Code duplicated, block: B:250:0x09a8  */
    /* JADX WARN: Code duplicated, block: B:252:0x09ac  */
    /* JADX WARN: Code duplicated, block: B:255:0x09b1  */
    /* JADX WARN: Code duplicated, block: B:257:0x09b4  */
    /* JADX WARN: Code duplicated, block: B:260:0x09bb  */
    /* JADX WARN: Code duplicated, block: B:263:0x09cd  */
    /* JADX WARN: Code duplicated, block: B:267:0x09de  */
    /* JADX WARN: Code duplicated, block: B:268:0x09e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:269:0x09e3  */
    /* JADX WARN: Code duplicated, block: B:270:0x09e7  */
    /* JADX WARN: Code duplicated, block: B:272:0x09eb  */
    /* JADX WARN: Code duplicated, block: B:273:0x09ee  */
    /* JADX WARN: Code duplicated, block: B:275:0x09f2  */
    /* JADX WARN: Code duplicated, block: B:276:0x0a01  */
    /* JADX WARN: Code duplicated, block: B:289:0x0690 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0271  */
    /* JADX WARN: Code duplicated, block: B:293:0x0435 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:295:0x0421 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:297:0x0476 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:298:0x0474 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0275  */
    /* JADX WARN: Code duplicated, block: B:79:0x038e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:82:0x0393  */
    /* JADX WARN: Code duplicated, block: B:94:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:96:0x03b7  */
    public final Object c(Context context, ST2 st2, InterfaceC4174fU interfaceC4174fU) {
        C5073ip2 c5073ip2;
        long jElapsedRealtime;
        C5608kp2 c5608kp2;
        Context context2;
        C4696hQ1 c4696hQ1;
        ST2 st3;
        AbstractC5144j6 abstractC5144j6;
        C4610h6 c4610h6;
        boolean z;
        String lowerCase;
        C4084f8 c4084f8;
        C3816e8 c3816e8;
        String str;
        EnumC2433Xk enumC2433Xk;
        String str2;
        EnumC2348Wo2 enumC2348Wo2;
        Object nu1;
        String str3;
        ST2 st4;
        S72 s72;
        String str4;
        C5608kp2 c5608kp3;
        String str5;
        C4084f8 c4084f9;
        String str6;
        C3816e8 c3816e9;
        String str7;
        long j;
        Object obj;
        C4205fb1 c4205fb1;
        String string;
        String string2;
        ArrayList arrayListA;
        long j2;
        ArrayList arrayList;
        String str8;
        Iterator it;
        ArrayList arrayList2;
        Set setT0;
        int size;
        String str9;
        String str10;
        List listM0;
        EnumC2348Wo2 enumC2348Wo3;
        C5766lQ1 c5766lQ1;
        String str11;
        String str12;
        C3816e8 c3816e10;
        Serializable serializableD;
        XU xu;
        String str13;
        C5766lQ1 c5766lQ2;
        long j3;
        List list;
        EnumC2348Wo2 enumC2348Wo4;
        S72 s73;
        String str14;
        String str15;
        String str16;
        C3816e8 c3816e11;
        Object obj2;
        C4084f8 c4084f10;
        int i;
        String str17;
        String str18;
        byte[] bArr;
        C4084f8 c4084f11;
        XU xu2;
        String str19;
        ST2 st5;
        String str20;
        String str21;
        List list2;
        C3816e8 c3816e12;
        long j4;
        String str22;
        String str23;
        EnumC2348Wo2 enumC2348Wo5;
        String str24;
        C5608kp2 c5608kp4;
        S72 s74;
        String str25;
        EnumC2348Wo2 enumC2348Wo6;
        C5766lQ1 c5766lQ3;
        String strEncodeToString;
        XU xu3;
        YJ1 yj1C;
        String strH;
        EnumC2348Wo2 enumC2348Wo7;
        XU xu4;
        EnumC2348Wo2 enumC2348Wo8;
        C3816e8 c3816e13;
        C4084f8 c4084f12;
        ST2 st6;
        C5766lQ1 c5766lQ4;
        List list3;
        long jElapsedRealtime2;
        C4084f8 c4084f13;
        C3816e8 c3816e14;
        C5766lQ1 c5766lQ5;
        String str26;
        Object objA;
        Object obj3;
        String str27;
        String str28;
        C4084f8 c4084f14;
        String str29;
        String str30;
        EnumC2348Wo2 enumC2348Wo9;
        C5608kp2 c5608kp5;
        StringBuilder sb;
        EnumC2348Wo2 enumC2348Wo10;
        ArrayList<C0874Ik> arrayList3;
        String str31;
        S72 s75;
        String str32;
        String string3;
        String strG;
        long jElapsedRealtime3;
        String str33;
        EnumC2348Wo2 enumC2348Wo11;
        XU xu5;
        List list4;
        String str34;
        String str35;
        String str36;
        ST2 st7;
        String str37;
        String str38;
        long j5;
        String str39;
        S72 s76;
        String str40;
        EnumC2433Xk enumC2433Xk2;
        EnumC0893Io2 enumC0893Io2;
        String str41;
        List list5;
        String str42;
        String str43;
        String str44;
        Object objB;
        String str45;
        String str46;
        String str47;
        EnumC2433Xk enumC2433Xk3;
        String str48;
        boolean z2;
        EnumC2348Wo2 enumC2348Wo12;
        DR0 dr0;
        boolean z3;
        String str49;
        EnumC2348Wo2 enumC2348Wo13;
        EnumC2348Wo2 enumC2348Wo14;
        String str50;
        String str51;
        String str52;
        EnumC2433Xk enumC2433Xk4;
        Object objC;
        String str53;
        EnumC2433Xk enumC2433Xk5;
        String str54;
        EnumC0893Io2 enumC0893Io3;
        EnumC2348Wo2 enumC2348Wo15;
        String str55;
        String str56;
        String str57;
        long j6;
        AbstractC9604zk c8532vk;
        C9336yk c9336yk;
        String str58;
        O63 o63E;
        C8532vk c8532vk2;
        String strE;
        String str59;
        AbstractC9604zk abstractC9604zk;
        O63 o63E2;
        boolean z4;
        EnumC2433Xk enumC2433Xk6;
        boolean z5;
        if (interfaceC4174fU instanceof C5073ip2) {
            c5073ip2 = (C5073ip2) interfaceC4174fU;
            int i2 = c5073ip2.k0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5073ip2.k0 = i2 - Integer.MIN_VALUE;
            } else {
                c5073ip2 = new C5073ip2(this, interfaceC4174fU);
            }
        } else {
            c5073ip2 = new C5073ip2(this, interfaceC4174fU);
        }
        Object obj4 = c5073ip2.i0;
        XU xu6 = XU.O;
        int i3 = c5073ip2.k0;
        EnumC2433Xk enumC2433Xk7 = EnumC2433Xk.AGENTIC;
        EnumC2348Wo2 enumC2348Wo16 = EnumC2348Wo2.BRAIN;
        EnumC2348Wo2 enumC2348Wo17 = EnumC2348Wo2.UNREAD;
        EnumC2348Wo2 enumC2348Wo18 = enumC2348Wo16;
        String str60 = "";
        switch (i3) {
            case 0:
                Gg3.i(obj4);
                jElapsedRealtime = SystemClock.elapsedRealtime();
                C4696hQ1 c4696hQ2 = new C4696hQ1();
                C5340jp2 c5340jp2 = new C5340jp2(context, c4696hQ2, null);
                c5073ip2.R = this;
                c5073ip2.S = context;
                c5073ip2.T = st2;
                c5073ip2.U = c4696hQ2;
                c5073ip2.g0 = jElapsedRealtime;
                c5073ip2.k0 = 1;
                Object objQ = AbstractC6885pb3.q(10000L, c5340jp2, c5073ip2);
                if (objQ == xu6) {
                    return xu6;
                }
                c5608kp2 = this;
                context2 = context;
                c4696hQ1 = c4696hQ2;
                obj4 = objQ;
                st3 = st2;
                abstractC5144j6 = (AbstractC5144j6) obj4;
                if (abstractC5144j6 instanceof C4610h6) {
                    c4610h6 = (C4610h6) abstractC5144j6;
                } else {
                    c4610h6 = null;
                }
                if (c4610h6 != null || (c4084f8 = c4610h6.a) == null) {
                    z = c4696hQ1.O;
                    c5608kp2.getClass();
                    if (z) {
                        lowerCase = "error";
                    } else if (abstractC5144j6 == null) {
                        lowerCase = "timeout";
                    } else if (abstractC5144j6 instanceof C4342g6) {
                        lowerCase = "agentic_off";
                    } else if (abstractC5144j6 instanceof C4074f6) {
                        lowerCase = ((C4074f6) abstractC5144j6).a.name().toLowerCase(Locale.ROOT);
                    } else {
                        lowerCase = "unknown";
                    }
                    return new C3200bp2(new C2556Yo2(lowerCase), SystemClock.elapsedRealtime() - jElapsedRealtime);
                }
                c3816e8 = c4084f8.c;
                if (!c3816e8.e) {
                    return new C3200bp2(new C2556Yo2("no_support_rules"), SystemClock.elapsedRealtime() - jElapsedRealtime);
                }
                String string4 = AbstractC5868ln2.s0(c3816e8.b("supportSign")).toString();
                str = "personal";
                String string5 = AbstractC5868ln2.s0(c3816e8.b("supportHold")).toString();
                enumC2433Xk = enumC2433Xk7;
                String strB = c3816e8.b("supportAllowed");
                Set set = AbstractC1620Po2.a;
                String str61 = st3.b;
                str2 = " ms=";
                String strE2 = AbstractC1620Po2.e(string4);
                enumC2348Wo2 = enumC2348Wo17;
                if (strE2.length() < 4 ? false : AbstractC5868ln2.x(AbstractC1620Po2.e(str61), strE2, false)) {
                    return new C3200bp2(new C2932ap2("from_bot", ""), SystemClock.elapsedRealtime() - jElapsedRealtime);
                }
                try {
                    ConnectivityManager connectivityManager = (ConnectivityManager) context2.getSystemService("connectivity");
                    nu1 = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (nu1 instanceof NU1) {
                    nu1 = null;
                }
                NetworkCapabilities networkCapabilities = (NetworkCapabilities) nu1;
                if (!(networkCapabilities != null && networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16))) {
                    return new C3200bp2(new C2452Xo2(EnumC0893Io2.OFFLINE, string5, string4, null), SystemClock.elapsedRealtime() - jElapsedRealtime);
                }
                str3 = null;
                S72 s72D = S72.g.d(context2);
                try {
                    c5073ip2.R = c5608kp2;
                    c5073ip2.S = st3;
                    c5073ip2.T = c4084f8;
                    c5073ip2.U = c3816e8;
                    c5073ip2.V = string4;
                    c5073ip2.W = string5;
                    c5073ip2.X = strB;
                    c5073ip2.Y = s72D;
                    c5073ip2.g0 = jElapsedRealtime;
                    c5073ip2.k0 = 2;
                    Object objD = AbstractC7301r83.d(s72D.f, c5073ip2);
                    xu6 = xu6;
                    if (objD == xu6) {
                        return xu6;
                    }
                    st4 = st3;
                    s72 = s72D;
                    str4 = strB;
                    c5608kp3 = c5608kp2;
                    str5 = string5;
                    c4084f9 = c4084f8;
                    str6 = string4;
                    c3816e9 = c3816e8;
                    obj4 = objD;
                    try {
                        obj = (C4205fb1) obj4;
                        str7 = str4;
                        j = jElapsedRealtime;
                        while (true) {
                            str9 = string2;
                            if (size > 0) {
                                i = size - 1;
                                str10 = str8;
                                if (((C0874Ik) arrayListA.get(i)).a != 1 && setT0.contains(AbstractC5868ln2.s0(((C0874Ik) arrayListA.get(i)).b).toString())) {
                                    size--;
                                    string2 = str9;
                                    str8 = str10;
                                }
                            } else {
                                str10 = str8;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        c3816e8 = c3816e9;
                        Object nu2 = new NU1(th);
                        str7 = str4;
                        j = jElapsedRealtime;
                        C3816e8 c3816e15 = c3816e8;
                        obj = nu2;
                        c3816e9 = c3816e15;
                    }
                    if (obj instanceof NU1) {
                        obj = str3;
                    }
                    c4205fb1 = (C4205fb1) obj;
                    if (c4205fb1 != null || (str18 = c4205fb1.h) == null || (string = AbstractC5868ln2.s0(str18).toString()) == null) {
                        string = "the owner";
                    } else {
                        if (!(string.length() > 0)) {
                            string = str3;
                        }
                        if (string == null) {
                            string = "the owner";
                        }
                    }
                    if (c4205fb1 != null || (str17 = c4205fb1.H) == null || (string2 = AbstractC5868ln2.s0(str17).toString()) == null) {
                        string2 = "Maya";
                    } else {
                        if (!(string2.length() > 0)) {
                            string2 = str3;
                        }
                        if (string2 == null) {
                            string2 = "Maya";
                        }
                    }
                    Set set2 = AbstractC1620Po2.a;
                    C5321jl c5321jl = C5321jl.a;
                    arrayListA = C5321jl.a(st4, 18);
                    XU xu7 = xu6;
                    j2 = j;
                    List listD0 = AbstractC5868ln2.d0(st4.b, new char[]{'\n'}, 0, 6);
                    str8 = string;
                    arrayList = new ArrayList(AbstractC7088qM.r(listD0, 10));
                    it = listD0.iterator();
                    while (it.hasNext()) {
                        AbstractC0094Ax.w((String) it.next(), arrayList);
                    }
                    arrayList2 = new ArrayList();
                    for (Object obj5 : arrayList) {
                        if (((String) obj5).length() > 0) {
                            arrayList2.add(obj5);
                        }
                    }
                    setT0 = AbstractC6552oM.t0(arrayList2);
                    size = arrayListA.size();
                    listM0 = AbstractC6552oM.m0(10, arrayListA.subList(0, size));
                    enumC2348Wo3 = EnumC2348Wo2.NONE;
                    c5766lQ1 = new C5766lQ1();
                    c5766lQ1.O = "";
                    C0789Ho2 c0789Ho2 = C0789Ho2.a;
                    c5073ip2.R = c5608kp3;
                    c5073ip2.S = st4;
                    c5073ip2.T = c4084f9;
                    c5073ip2.U = c3816e9;
                    c5073ip2.V = str6;
                    c5073ip2.W = str5;
                    c5073ip2.X = str7;
                    c5073ip2.Y = s72;
                    str11 = str10;
                    c5073ip2.Z = str11;
                    c5073ip2.a0 = str9;
                    c5073ip2.b0 = listM0;
                    c5073ip2.c0 = enumC2348Wo3;
                    str12 = str7;
                    c5073ip2.d0 = "-";
                    c5073ip2.e0 = c5766lQ1;
                    c3816e10 = c3816e9;
                    c5073ip2.g0 = j2;
                    c5073ip2.k0 = 3;
                    serializableD = c0789Ho2.d(st4.a, c5073ip2);
                    xu = xu7;
                    if (serializableD == xu) {
                        return xu;
                    }
                    str13 = "-";
                    c5766lQ2 = c5766lQ1;
                    j3 = j2;
                    list = listM0;
                    enumC2348Wo4 = enumC2348Wo3;
                    s73 = s72;
                    str14 = str9;
                    str15 = str12;
                    str16 = str11;
                    c3816e11 = c3816e10;
                    C4084f8 c4084f15 = c4084f9;
                    obj2 = serializableD;
                    c4084f10 = c4084f15;
                    bArr = (byte[]) obj2;
                    if (bArr != null) {
                        strEncodeToString = Base64.getEncoder().encodeToString(bArr);
                        xu3 = xu;
                        yj1C = C0675Gm0.Q.C(c4084f10, C0653Gg2.s0);
                        strH = "They sent a picture with this message, but it could not be looked at. Do not guess what it shows.";
                        if (yj1C != null) {
                            list3 = list;
                            jElapsedRealtime2 = SystemClock.elapsedRealtime();
                            String str62 = st4.b;
                            c5073ip2.R = c5608kp3;
                            c5073ip2.S = st4;
                            c5073ip2.T = c4084f10;
                            c5073ip2.U = c3816e11;
                            c5073ip2.V = str6;
                            c5073ip2.W = str5;
                            c5073ip2.X = str15;
                            c5073ip2.Y = s73;
                            c5073ip2.Z = str16;
                            c5073ip2.a0 = str14;
                            c4084f13 = c4084f10;
                            c5073ip2.b0 = list3;
                            c3816e14 = c3816e11;
                            enumC2348Wo7 = enumC2348Wo2;
                            c5073ip2.c0 = enumC2348Wo7;
                            c5073ip2.d0 = "They sent a picture with this message, but it could not be looked at. Do not guess what it shows.";
                            c5073ip2.e0 = c5766lQ2;
                            c5073ip2.f0 = strEncodeToString;
                            c5766lQ5 = c5766lQ2;
                            str26 = str15;
                            c5073ip2.g0 = j3;
                            c5073ip2.h0 = jElapsedRealtime2;
                            c5073ip2.k0 = 4;
                            objA = c5608kp3.a(yj1C, strEncodeToString, str62, c5073ip2);
                            xu4 = xu3;
                            if (objA == xu4) {
                                return xu4;
                            }
                            obj3 = objA;
                            str27 = str16;
                            str28 = str6;
                            list = list3;
                            c3816e13 = c3816e14;
                            c4084f14 = c4084f13;
                            str29 = str26;
                            str30 = strEncodeToString;
                            enumC2348Wo9 = enumC2348Wo7;
                            st6 = st4;
                            c5608kp5 = c5608kp3;
                            c5766lQ4 = c5766lQ5;
                            dr0 = (DR0) obj3;
                            File file = AbstractC3806e6.a;
                            c5608kp5.getClass();
                            z3 = dr0 instanceof BR0;
                            if (z3) {
                                str49 = "seen";
                                c5608kp3 = c5608kp5;
                            } else {
                                c5608kp3 = c5608kp5;
                                if (dr0 instanceof AR0) {
                                    str49 = "refused";
                                } else {
                                    if (dr0 instanceof C9520zR0) {
                                        throw new C6288nN();
                                    }
                                    str49 = "missed";
                                }
                            }
                            String str63 = str49;
                            long jElapsedRealtime4 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                            strEncodeToString = str30;
                            S72 s77 = s73;
                            StringBuilder sb2 = new StringBuilder("SUPPORT image look=");
                            sb2.append(str63);
                            str2 = str2;
                            sb2.append(str2);
                            sb2.append(jElapsedRealtime4);
                            AbstractC3806e6.c(sb2.toString());
                            if (z3) {
                                EnumC2348Wo2 enumC2348Wo19 = EnumC2348Wo2.EYES;
                                String str64 = ((BR0) dr0).a;
                                c5766lQ4.O = str64;
                                strH = AbstractC1329Mu.h("They sent a picture with this message. A model that can see looked at it and described it as: ", str64);
                                enumC2348Wo8 = enumC2348Wo19;
                            } else {
                                enumC2348Wo8 = enumC2348Wo9;
                            }
                            str16 = str27;
                            str15 = str29;
                            str6 = str28;
                            c4084f12 = c4084f14;
                            s73 = s77;
                        } else {
                            C3816e8 c3816e16 = c3816e11;
                            C5766lQ1 c5766lQ6 = c5766lQ2;
                            enumC2348Wo7 = enumC2348Wo2;
                            xu4 = xu3;
                            enumC2348Wo8 = enumC2348Wo7;
                            c3816e13 = c3816e16;
                            c4084f12 = c4084f10;
                            st6 = st4;
                            c5766lQ4 = c5766lQ6;
                        }
                        enumC2348Wo12 = enumC2348Wo8;
                        if (enumC2348Wo8 == enumC2348Wo7 || !c4084f12.a.f) {
                            enumC2348Wo5 = enumC2348Wo7;
                            list2 = list;
                            c5608kp4 = c5608kp3;
                            j4 = j3;
                            str25 = str16;
                            enumC2348Wo6 = enumC2348Wo12;
                            str22 = null;
                            ST2 st8 = st6;
                            c4084f11 = c4084f12;
                            st5 = st8;
                            C3816e8 c3816e17 = c3816e13;
                            xu2 = xu4;
                            str20 = str6;
                            str24 = str5;
                            s74 = s73;
                            c5766lQ3 = c5766lQ4;
                            str23 = str15;
                            str19 = str14;
                            str21 = strH;
                            c3816e12 = c3816e17;
                        } else {
                            enumC2348Wo5 = enumC2348Wo7;
                            str22 = strEncodeToString;
                            c5608kp4 = c5608kp3;
                            c3816e12 = c3816e13;
                            xu2 = xu4;
                            str25 = str16;
                            str20 = str6;
                            enumC2348Wo6 = enumC2348Wo18;
                            str24 = str5;
                            s74 = s73;
                            c5766lQ3 = c5766lQ4;
                            str23 = str15;
                            str19 = str14;
                            str21 = "They sent a picture with this message. It is attached to this request: look at it.";
                            list2 = list;
                            j4 = j3;
                            ST2 st9 = st6;
                            c4084f11 = c4084f12;
                            st5 = st9;
                        }
                    } else {
                        c4084f11 = c4084f10;
                        C5766lQ1 c5766lQ7 = c5766lQ2;
                        String str65 = str15;
                        xu2 = xu;
                        str19 = str14;
                        st5 = st4;
                        str20 = str6;
                        str21 = str13;
                        list2 = list;
                        c3816e12 = c3816e11;
                        j4 = j3;
                        str22 = null;
                        str23 = str65;
                        enumC2348Wo5 = enumC2348Wo2;
                        str24 = str5;
                        c5608kp4 = c5608kp3;
                        s74 = s73;
                        str25 = str16;
                        enumC2348Wo6 = enumC2348Wo4;
                        c5766lQ3 = c5766lQ7;
                    }
                    sb = new StringBuilder();
                    enumC2348Wo10 = enumC2348Wo6;
                    sb.append(st5.b);
                    arrayList3 = new ArrayList();
                    for (Object obj6 : list2) {
                        S72 s78 = s74;
                        String str66 = str23;
                        String str67 = str24;
                        if (((C0874Ik) obj6).a == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            arrayList3.add(obj6);
                        }
                        str24 = str67;
                        s74 = s78;
                        str23 = str66;
                    }
                    str31 = str23;
                    s75 = s74;
                    str32 = str24;
                    for (C0874Ik c0874Ik : arrayList3) {
                        sb.append('\n');
                        sb.append(c0874Ik.b);
                    }
                    if (((CharSequence) c5766lQ3.O).length() > 0) {
                        sb.append('\n');
                        sb.append((String) c5766lQ3.O);
                    }
                    string3 = sb.toString();
                    strG = NK.g(c3816e12.a("supportSystem", new C5911ly1("owner", str25), new C5911ly1("assistant", str19)), "\n\n", c3816e12.b("supportKb"));
                    jElapsedRealtime3 = 75000 - (SystemClock.elapsedRealtime() - j4);
                    if (jElapsedRealtime3 >= 10000) {
                        String strD = d(c3816e12, st5, list2, str25, str19, str21);
                        c5073ip2.R = st5;
                        c5073ip2.S = c3816e12;
                        c5073ip2.T = str20;
                        c5073ip2.U = str32;
                        c5073ip2.V = str31;
                        st7 = st5;
                        c5073ip2.W = s75;
                        c5073ip2.X = str25;
                        c5073ip2.Y = str19;
                        c5073ip2.Z = list2;
                        c5073ip2.a0 = enumC2348Wo10;
                        c5073ip2.b0 = str21;
                        str41 = str22;
                        c5073ip2.c0 = str41;
                        c5073ip2.d0 = string3;
                        c5073ip2.e0 = strG;
                        list5 = list2;
                        c5073ip2.f0 = enumC2433Xk;
                        c5073ip2.g0 = j4;
                        c5073ip2.k0 = 5;
                        str36 = str32;
                        str42 = str21;
                        str43 = str2;
                        j5 = j4;
                        str33 = str;
                        str44 = str20;
                        enumC2348Wo11 = enumC2348Wo5;
                        str40 = strG;
                        objB = c5608kp4.b(c4084f11, strG, strD, str41, jElapsedRealtime3, c5073ip2);
                        xu5 = xu2;
                        if (objB == xu5) {
                            return xu5;
                        }
                        str45 = str41;
                        str46 = str19;
                        str35 = string3;
                        str47 = str44;
                        enumC2433Xk3 = enumC2433Xk;
                        str38 = str42;
                        str48 = str31;
                        s76 = s75;
                        list4 = list5;
                        c8532vk = (AbstractC9604zk) objB;
                        if (c8532vk instanceof C9336yk) {
                            c9336yk = (C9336yk) c8532vk;
                        } else {
                            c9336yk = null;
                        }
                        if (c9336yk != null) {
                            str58 = c9336yk.a;
                        } else {
                            str58 = null;
                        }
                        if (str45 != null && str58 != null && AbstractC8698wM2.a(str58) != null) {
                            c8532vk = new C8532vk("vision_echo");
                        }
                        o63E = e(str35, str48, str47, str46, c8532vk);
                        if (o63E instanceof C1412No2) {
                            C1412No2 c1412No2 = (C1412No2) o63E;
                            return new C3200bp2(new C2660Zo2(c1412No2.c, c1412No2.d, c1412No2.e, c1412No2.f, enumC2433Xk, enumC2348Wo10, str47), SystemClock.elapsedRealtime() - j5);
                        }
                        if (o63E instanceof C1516Oo2) {
                            return new C3200bp2(new C2932ap2(str33, ((C1516Oo2) o63E).c), SystemClock.elapsedRealtime() - j5);
                        }
                        if (o63E instanceof C1308Mo2) {
                            C1308Mo2 c1308Mo2 = (C1308Mo2) o63E;
                            if (c8532vk instanceof C8532vk) {
                                c8532vk2 = (C8532vk) c8532vk;
                            } else {
                                c8532vk2 = null;
                            }
                            if (c8532vk2 != null || (str59 = c8532vk2.a) == null) {
                                strE = null;
                            } else {
                                strE = AbstractC6079mb1.e(" (", str59, ")");
                            }
                            if (strE == null) {
                                strE = str60;
                            }
                            File file2 = AbstractC3806e6.a;
                            EnumC0893Io2 enumC0893Io4 = c1308Mo2.c;
                            String str68 = str47;
                            AbstractC3806e6.c("SUPPORT agentic gave no reply why=" + enumC0893Io4.O + strE + str43 + (SystemClock.elapsedRealtime() - j5) + " - trying the helper");
                            str34 = str46;
                            str39 = str48;
                            str37 = str68;
                            enumC0893Io2 = enumC0893Io4;
                        } else {
                            String str69 = str47;
                            str34 = str46;
                            str39 = str48;
                            str37 = str69;
                            enumC0893Io2 = null;
                        }
                        enumC2433Xk2 = enumC2433Xk3;
                    } else {
                        str33 = str;
                        enumC2348Wo11 = enumC2348Wo5;
                        xu5 = xu2;
                        String str70 = str20;
                        enumC2348Wo18 = enumC2348Wo18;
                        list4 = list2;
                        str34 = str19;
                        c3816e12 = c3816e12;
                        str25 = str25;
                        str35 = string3;
                        str36 = str32;
                        st7 = st5;
                        str37 = str70;
                        str38 = str21;
                        j5 = j4;
                        str39 = str31;
                        s76 = s75;
                        enumC2348Wo10 = enumC2348Wo10;
                        str40 = strG;
                        enumC2433Xk2 = null;
                        enumC0893Io2 = null;
                    }
                    if (90000 - (SystemClock.elapsedRealtime() - j5) < 15000) {
                        if (enumC0893Io2 == null) {
                            enumC0893Io2 = EnumC0893Io2.TIMEOUT;
                        }
                        return new C3200bp2(new C2452Xo2(enumC0893Io2, str36, str37, enumC2433Xk2), SystemClock.elapsedRealtime() - j5);
                    }
                    if (enumC2348Wo10 == enumC2348Wo18) {
                        enumC2348Wo13 = enumC2348Wo11;
                    } else {
                        enumC2348Wo13 = enumC2348Wo10;
                    }
                    if (enumC2348Wo10 == enumC2348Wo18) {
                        str38 = "They sent a picture with this message, but it could not be looked at. Do not guess what it shows.";
                    }
                    String strD2 = d(c3816e12, st7, list4, str25, str34, str38);
                    C5321jl c5321jl2 = C5321jl.a;
                    long jElapsedRealtime5 = 90000 - (SystemClock.elapsedRealtime() - j5);
                    c5073ip2.R = str37;
                    c5073ip2.S = str36;
                    c5073ip2.T = str39;
                    c5073ip2.U = str34;
                    c5073ip2.V = str35;
                    c5073ip2.W = enumC2433Xk2;
                    c5073ip2.X = enumC0893Io2;
                    c5073ip2.Y = enumC2348Wo13;
                    enumC2348Wo14 = enumC2348Wo13;
                    c5073ip2.Z = null;
                    c5073ip2.a0 = null;
                    c5073ip2.b0 = null;
                    c5073ip2.c0 = null;
                    c5073ip2.d0 = null;
                    c5073ip2.e0 = null;
                    c5073ip2.f0 = null;
                    c5073ip2.g0 = j5;
                    c5073ip2.k0 = 6;
                    str50 = str36;
                    str51 = str39;
                    str52 = str34;
                    enumC2433Xk4 = enumC2433Xk2;
                    objC = c5321jl2.c(s76, str40, strD2, jElapsedRealtime5, c5073ip2);
                    if (objC == xu5) {
                        return xu5;
                    }
                    str53 = str50;
                    enumC2433Xk5 = enumC2433Xk4;
                    obj4 = objC;
                    str54 = str35;
                    enumC0893Io3 = enumC0893Io2;
                    enumC2348Wo15 = enumC2348Wo14;
                    str55 = str52;
                    str56 = str51;
                    str57 = str37;
                    j6 = j5;
                    abstractC9604zk = (AbstractC9604zk) obj4;
                    o63E2 = e(str54, str56, str57, str55, abstractC9604zk);
                    z4 = o63E2 instanceof C1412No2;
                    enumC2433Xk6 = EnumC2433Xk.HELPER;
                    if (z4) {
                        C1412No2 c1412No3 = (C1412No2) o63E2;
                        return new C3200bp2(new C2660Zo2(c1412No3.c, c1412No3.d, c1412No3.e, c1412No3.f, enumC2433Xk6, enumC2348Wo15, str57), SystemClock.elapsedRealtime() - j6);
                    }
                    if (o63E2 instanceof C1516Oo2) {
                        return new C3200bp2(new C2932ap2(str33, ((C1516Oo2) o63E2).c), SystemClock.elapsedRealtime() - j6);
                    }
                    if (o63E2 instanceof C1308Mo2) {
                        throw new C6288nN();
                    }
                    z5 = abstractC9604zk instanceof C8800wk;
                    if (!z5) {
                        enumC0893Io3 = null;
                    }
                    if (enumC0893Io3 == null) {
                        enumC0893Io3 = ((C1308Mo2) o63E2).c;
                    }
                    if (!z5) {
                        enumC2433Xk5 = enumC2433Xk6;
                    }
                    return new C3200bp2(new C2452Xo2(enumC0893Io3, str53, str57, enumC2433Xk5), SystemClock.elapsedRealtime() - j6);
                } catch (Throwable th3) {
                    th = th3;
                    xu6 = xu6;
                    st4 = st3;
                    s72 = s72D;
                    str4 = strB;
                    c5608kp3 = c5608kp2;
                    str5 = string5;
                    c4084f9 = c4084f8;
                    str6 = string4;
                    Object nu3 = new NU1(th);
                    str7 = str4;
                    j = jElapsedRealtime;
                    C3816e8 c3816e18 = c3816e8;
                    obj = nu3;
                    c3816e9 = c3816e18;
                    if (obj instanceof NU1) {
                        obj = str3;
                    }
                    c4205fb1 = (C4205fb1) obj;
                    if (c4205fb1 != null) {
                        string = "the owner";
                    } else {
                        string = "the owner";
                    }
                    if (c4205fb1 != null) {
                        string2 = "Maya";
                    } else {
                        string2 = "Maya";
                    }
                    Set set3 = AbstractC1620Po2.a;
                    C5321jl c5321jl3 = C5321jl.a;
                    arrayListA = C5321jl.a(st4, 18);
                    XU xu8 = xu6;
                    j2 = j;
                    List listD1 = AbstractC5868ln2.d0(st4.b, new char[]{'\n'}, 0, 6);
                    str8 = string;
                    arrayList = new ArrayList(AbstractC7088qM.r(listD1, 10));
                    it = listD1.iterator();
                    while (it.hasNext()) {
                        AbstractC0094Ax.w((String) it.next(), arrayList);
                    }
                    arrayList2 = new ArrayList();
                    while (r7.hasNext()) {
                        if (((String) obj5).length() > 0) {
                            arrayList2.add(obj5);
                        }
                    }
                    setT0 = AbstractC6552oM.t0(arrayList2);
                    size = arrayListA.size();
                    while (true) {
                        str9 = string2;
                        if (size > 0) {
                            i = size - 1;
                            str10 = str8;
                            if (((C0874Ik) arrayListA.get(i)).a != 1) {
                            }
                        } else {
                            str10 = str8;
                        }
                        size--;
                        string2 = str9;
                        str8 = str10;
                    }
                    listM0 = AbstractC6552oM.m0(10, arrayListA.subList(0, size));
                    enumC2348Wo3 = EnumC2348Wo2.NONE;
                    c5766lQ1 = new C5766lQ1();
                    c5766lQ1.O = "";
                    C0789Ho2 c0789Ho3 = C0789Ho2.a;
                    c5073ip2.R = c5608kp3;
                    c5073ip2.S = st4;
                    c5073ip2.T = c4084f9;
                    c5073ip2.U = c3816e9;
                    c5073ip2.V = str6;
                    c5073ip2.W = str5;
                    c5073ip2.X = str7;
                    c5073ip2.Y = s72;
                    str11 = str10;
                    c5073ip2.Z = str11;
                    c5073ip2.a0 = str9;
                    c5073ip2.b0 = listM0;
                    c5073ip2.c0 = enumC2348Wo3;
                    str12 = str7;
                    c5073ip2.d0 = "-";
                    c5073ip2.e0 = c5766lQ1;
                    c3816e10 = c3816e9;
                    c5073ip2.g0 = j2;
                    c5073ip2.k0 = 3;
                    serializableD = c0789Ho3.d(st4.a, c5073ip2);
                    xu = xu8;
                    if (serializableD == xu) {
                        return xu;
                    }
                    str13 = "-";
                    c5766lQ2 = c5766lQ1;
                    j3 = j2;
                    list = listM0;
                    enumC2348Wo4 = enumC2348Wo3;
                    s73 = s72;
                    str14 = str9;
                    str15 = str12;
                    str16 = str11;
                    c3816e11 = c3816e10;
                    C4084f8 c4084f16 = c4084f9;
                    obj2 = serializableD;
                    c4084f10 = c4084f16;
                    bArr = (byte[]) obj2;
                    if (bArr != null) {
                        strEncodeToString = Base64.getEncoder().encodeToString(bArr);
                        xu3 = xu;
                        yj1C = C0675Gm0.Q.C(c4084f10, C0653Gg2.s0);
                        strH = "They sent a picture with this message, but it could not be looked at. Do not guess what it shows.";
                        if (yj1C != null) {
                            list3 = list;
                            jElapsedRealtime2 = SystemClock.elapsedRealtime();
                            String str610 = st4.b;
                            c5073ip2.R = c5608kp3;
                            c5073ip2.S = st4;
                            c5073ip2.T = c4084f10;
                            c5073ip2.U = c3816e11;
                            c5073ip2.V = str6;
                            c5073ip2.W = str5;
                            c5073ip2.X = str15;
                            c5073ip2.Y = s73;
                            c5073ip2.Z = str16;
                            c5073ip2.a0 = str14;
                            c4084f13 = c4084f10;
                            c5073ip2.b0 = list3;
                            c3816e14 = c3816e11;
                            enumC2348Wo7 = enumC2348Wo2;
                            c5073ip2.c0 = enumC2348Wo7;
                            c5073ip2.d0 = "They sent a picture with this message, but it could not be looked at. Do not guess what it shows.";
                            c5073ip2.e0 = c5766lQ2;
                            c5073ip2.f0 = strEncodeToString;
                            c5766lQ5 = c5766lQ2;
                            str26 = str15;
                            c5073ip2.g0 = j3;
                            c5073ip2.h0 = jElapsedRealtime2;
                            c5073ip2.k0 = 4;
                            objA = c5608kp3.a(yj1C, strEncodeToString, str610, c5073ip2);
                            xu4 = xu3;
                            if (objA == xu4) {
                                return xu4;
                            }
                            obj3 = objA;
                            str27 = str16;
                            str28 = str6;
                            list = list3;
                            c3816e13 = c3816e14;
                            c4084f14 = c4084f13;
                            str29 = str26;
                            str30 = strEncodeToString;
                            enumC2348Wo9 = enumC2348Wo7;
                            st6 = st4;
                            c5608kp5 = c5608kp3;
                            c5766lQ4 = c5766lQ5;
                            dr0 = (DR0) obj3;
                            File file3 = AbstractC3806e6.a;
                            c5608kp5.getClass();
                            z3 = dr0 instanceof BR0;
                            if (z3) {
                                str49 = "seen";
                                c5608kp3 = c5608kp5;
                            } else {
                                c5608kp3 = c5608kp5;
                                if (dr0 instanceof AR0) {
                                    str49 = "refused";
                                } else {
                                    if (dr0 instanceof C9520zR0) {
                                        throw new C6288nN();
                                    }
                                    str49 = "missed";
                                }
                            }
                            String str611 = str49;
                            long jElapsedRealtime6 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                            strEncodeToString = str30;
                            S72 s79 = s73;
                            StringBuilder sb3 = new StringBuilder("SUPPORT image look=");
                            sb3.append(str611);
                            str2 = str2;
                            sb3.append(str2);
                            sb3.append(jElapsedRealtime6);
                            AbstractC3806e6.c(sb3.toString());
                            if (z3) {
                                EnumC2348Wo2 enumC2348Wo110 = EnumC2348Wo2.EYES;
                                String str612 = ((BR0) dr0).a;
                                c5766lQ4.O = str612;
                                strH = AbstractC1329Mu.h("They sent a picture with this message. A model that can see looked at it and described it as: ", str612);
                                enumC2348Wo8 = enumC2348Wo110;
                            } else {
                                enumC2348Wo8 = enumC2348Wo9;
                            }
                            str16 = str27;
                            str15 = str29;
                            str6 = str28;
                            c4084f12 = c4084f14;
                            s73 = s79;
                        } else {
                            C3816e8 c3816e19 = c3816e11;
                            C5766lQ1 c5766lQ8 = c5766lQ2;
                            enumC2348Wo7 = enumC2348Wo2;
                            xu4 = xu3;
                            enumC2348Wo8 = enumC2348Wo7;
                            c3816e13 = c3816e19;
                            c4084f12 = c4084f10;
                            st6 = st4;
                            c5766lQ4 = c5766lQ8;
                        }
                        enumC2348Wo12 = enumC2348Wo8;
                        if (enumC2348Wo8 == enumC2348Wo7) {
                            enumC2348Wo5 = enumC2348Wo7;
                            list2 = list;
                            c5608kp4 = c5608kp3;
                            j4 = j3;
                            str25 = str16;
                            enumC2348Wo6 = enumC2348Wo12;
                            str22 = null;
                            ST2 st10 = st6;
                            c4084f11 = c4084f12;
                            st5 = st10;
                            C3816e8 c3816e110 = c3816e13;
                            xu2 = xu4;
                            str20 = str6;
                            str24 = str5;
                            s74 = s73;
                            c5766lQ3 = c5766lQ4;
                            str23 = str15;
                            str19 = str14;
                            str21 = strH;
                            c3816e12 = c3816e110;
                        } else {
                            enumC2348Wo5 = enumC2348Wo7;
                            list2 = list;
                            c5608kp4 = c5608kp3;
                            j4 = j3;
                            str25 = str16;
                            enumC2348Wo6 = enumC2348Wo12;
                            str22 = null;
                            ST2 st11 = st6;
                            c4084f11 = c4084f12;
                            st5 = st11;
                            C3816e8 c3816e111 = c3816e13;
                            xu2 = xu4;
                            str20 = str6;
                            str24 = str5;
                            s74 = s73;
                            c5766lQ3 = c5766lQ4;
                            str23 = str15;
                            str19 = str14;
                            str21 = strH;
                            c3816e12 = c3816e111;
                        }
                    } else {
                        c4084f11 = c4084f10;
                        C5766lQ1 c5766lQ9 = c5766lQ2;
                        String str613 = str15;
                        xu2 = xu;
                        str19 = str14;
                        st5 = st4;
                        str20 = str6;
                        str21 = str13;
                        list2 = list;
                        c3816e12 = c3816e11;
                        j4 = j3;
                        str22 = null;
                        str23 = str613;
                        enumC2348Wo5 = enumC2348Wo2;
                        str24 = str5;
                        c5608kp4 = c5608kp3;
                        s74 = s73;
                        str25 = str16;
                        enumC2348Wo6 = enumC2348Wo4;
                        c5766lQ3 = c5766lQ9;
                    }
                    sb = new StringBuilder();
                    enumC2348Wo10 = enumC2348Wo6;
                    sb.append(st5.b);
                    arrayList3 = new ArrayList();
                    while (r31.hasNext()) {
                        S72 s710 = s74;
                        String str614 = str23;
                        String str615 = str24;
                        if (((C0874Ik) obj6).a == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            arrayList3.add(obj6);
                        }
                        str24 = str615;
                        s74 = s710;
                        str23 = str614;
                    }
                    str31 = str23;
                    s75 = s74;
                    str32 = str24;
                    while (r7.hasNext()) {
                        sb.append('\n');
                        sb.append(c0874Ik.b);
                    }
                    if (((CharSequence) c5766lQ3.O).length() > 0) {
                        sb.append('\n');
                        sb.append((String) c5766lQ3.O);
                    }
                    string3 = sb.toString();
                    strG = NK.g(c3816e12.a("supportSystem", new C5911ly1("owner", str25), new C5911ly1("assistant", str19)), "\n\n", c3816e12.b("supportKb"));
                    jElapsedRealtime3 = 75000 - (SystemClock.elapsedRealtime() - j4);
                    if (jElapsedRealtime3 >= 10000) {
                        String strD3 = d(c3816e12, st5, list2, str25, str19, str21);
                        c5073ip2.R = st5;
                        c5073ip2.S = c3816e12;
                        c5073ip2.T = str20;
                        c5073ip2.U = str32;
                        c5073ip2.V = str31;
                        st7 = st5;
                        c5073ip2.W = s75;
                        c5073ip2.X = str25;
                        c5073ip2.Y = str19;
                        c5073ip2.Z = list2;
                        c5073ip2.a0 = enumC2348Wo10;
                        c5073ip2.b0 = str21;
                        str41 = str22;
                        c5073ip2.c0 = str41;
                        c5073ip2.d0 = string3;
                        c5073ip2.e0 = strG;
                        list5 = list2;
                        c5073ip2.f0 = enumC2433Xk;
                        c5073ip2.g0 = j4;
                        c5073ip2.k0 = 5;
                        str36 = str32;
                        str42 = str21;
                        str43 = str2;
                        j5 = j4;
                        str33 = str;
                        str44 = str20;
                        enumC2348Wo11 = enumC2348Wo5;
                        str40 = strG;
                        objB = c5608kp4.b(c4084f11, strG, strD3, str41, jElapsedRealtime3, c5073ip2);
                        xu5 = xu2;
                        if (objB == xu5) {
                            return xu5;
                        }
                        str45 = str41;
                        str46 = str19;
                        str35 = string3;
                        str47 = str44;
                        enumC2433Xk3 = enumC2433Xk;
                        str38 = str42;
                        str48 = str31;
                        s76 = s75;
                        list4 = list5;
                        c8532vk = (AbstractC9604zk) objB;
                        if (c8532vk instanceof C9336yk) {
                            c9336yk = (C9336yk) c8532vk;
                        } else {
                            c9336yk = null;
                        }
                        if (c9336yk != null) {
                            str58 = c9336yk.a;
                        } else {
                            str58 = null;
                        }
                        if (str45 != null) {
                            c8532vk = new C8532vk("vision_echo");
                        }
                        o63E = e(str35, str48, str47, str46, c8532vk);
                        if (o63E instanceof C1412No2) {
                            C1412No2 c1412No4 = (C1412No2) o63E;
                            return new C3200bp2(new C2660Zo2(c1412No4.c, c1412No4.d, c1412No4.e, c1412No4.f, enumC2433Xk, enumC2348Wo10, str47), SystemClock.elapsedRealtime() - j5);
                        }
                        if (o63E instanceof C1516Oo2) {
                            return new C3200bp2(new C2932ap2(str33, ((C1516Oo2) o63E).c), SystemClock.elapsedRealtime() - j5);
                        }
                        if (o63E instanceof C1308Mo2) {
                            C1308Mo2 c1308Mo3 = (C1308Mo2) o63E;
                            if (c8532vk instanceof C8532vk) {
                                c8532vk2 = (C8532vk) c8532vk;
                            } else {
                                c8532vk2 = null;
                            }
                            if (c8532vk2 != null) {
                                strE = null;
                            } else {
                                strE = null;
                            }
                            if (strE == null) {
                                strE = str60;
                            }
                            File file4 = AbstractC3806e6.a;
                            EnumC0893Io2 enumC0893Io5 = c1308Mo3.c;
                            String str616 = str47;
                            AbstractC3806e6.c("SUPPORT agentic gave no reply why=" + enumC0893Io5.O + strE + str43 + (SystemClock.elapsedRealtime() - j5) + " - trying the helper");
                            str34 = str46;
                            str39 = str48;
                            str37 = str616;
                            enumC0893Io2 = enumC0893Io5;
                        } else {
                            String str617 = str47;
                            str34 = str46;
                            str39 = str48;
                            str37 = str617;
                            enumC0893Io2 = null;
                        }
                        enumC2433Xk2 = enumC2433Xk3;
                    } else {
                        str33 = str;
                        enumC2348Wo11 = enumC2348Wo5;
                        xu5 = xu2;
                        String str71 = str20;
                        enumC2348Wo18 = enumC2348Wo18;
                        list4 = list2;
                        str34 = str19;
                        c3816e12 = c3816e12;
                        str25 = str25;
                        str35 = string3;
                        str36 = str32;
                        st7 = st5;
                        str37 = str71;
                        str38 = str21;
                        j5 = j4;
                        str39 = str31;
                        s76 = s75;
                        enumC2348Wo10 = enumC2348Wo10;
                        str40 = strG;
                        enumC2433Xk2 = null;
                        enumC0893Io2 = null;
                    }
                    if (90000 - (SystemClock.elapsedRealtime() - j5) < 15000) {
                        if (enumC0893Io2 == null) {
                            enumC0893Io2 = EnumC0893Io2.TIMEOUT;
                        }
                        return new C3200bp2(new C2452Xo2(enumC0893Io2, str36, str37, enumC2433Xk2), SystemClock.elapsedRealtime() - j5);
                    }
                    if (enumC2348Wo10 == enumC2348Wo18) {
                        enumC2348Wo13 = enumC2348Wo11;
                    } else {
                        enumC2348Wo13 = enumC2348Wo10;
                    }
                    if (enumC2348Wo10 == enumC2348Wo18) {
                        str38 = "They sent a picture with this message, but it could not be looked at. Do not guess what it shows.";
                    }
                    String strD4 = d(c3816e12, st7, list4, str25, str34, str38);
                    C5321jl c5321jl4 = C5321jl.a;
                    long jElapsedRealtime7 = 90000 - (SystemClock.elapsedRealtime() - j5);
                    c5073ip2.R = str37;
                    c5073ip2.S = str36;
                    c5073ip2.T = str39;
                    c5073ip2.U = str34;
                    c5073ip2.V = str35;
                    c5073ip2.W = enumC2433Xk2;
                    c5073ip2.X = enumC0893Io2;
                    c5073ip2.Y = enumC2348Wo13;
                    enumC2348Wo14 = enumC2348Wo13;
                    c5073ip2.Z = null;
                    c5073ip2.a0 = null;
                    c5073ip2.b0 = null;
                    c5073ip2.c0 = null;
                    c5073ip2.d0 = null;
                    c5073ip2.e0 = null;
                    c5073ip2.f0 = null;
                    c5073ip2.g0 = j5;
                    c5073ip2.k0 = 6;
                    str50 = str36;
                    str51 = str39;
                    str52 = str34;
                    enumC2433Xk4 = enumC2433Xk2;
                    objC = c5321jl4.c(s76, str40, strD4, jElapsedRealtime7, c5073ip2);
                    if (objC == xu5) {
                        return xu5;
                    }
                    str53 = str50;
                    enumC2433Xk5 = enumC2433Xk4;
                    obj4 = objC;
                    str54 = str35;
                    enumC0893Io3 = enumC0893Io2;
                    enumC2348Wo15 = enumC2348Wo14;
                    str55 = str52;
                    str56 = str51;
                    str57 = str37;
                    j6 = j5;
                    abstractC9604zk = (AbstractC9604zk) obj4;
                    o63E2 = e(str54, str56, str57, str55, abstractC9604zk);
                    z4 = o63E2 instanceof C1412No2;
                    enumC2433Xk6 = EnumC2433Xk.HELPER;
                    if (z4) {
                        C1412No2 c1412No5 = (C1412No2) o63E2;
                        return new C3200bp2(new C2660Zo2(c1412No5.c, c1412No5.d, c1412No5.e, c1412No5.f, enumC2433Xk6, enumC2348Wo15, str57), SystemClock.elapsedRealtime() - j6);
                    }
                    if (o63E2 instanceof C1516Oo2) {
                        return new C3200bp2(new C2932ap2(str33, ((C1516Oo2) o63E2).c), SystemClock.elapsedRealtime() - j6);
                    }
                    if (o63E2 instanceof C1308Mo2) {
                        throw new C6288nN();
                    }
                    z5 = abstractC9604zk instanceof C8800wk;
                    if (!z5) {
                        enumC0893Io3 = null;
                    }
                    if (enumC0893Io3 == null) {
                        enumC0893Io3 = ((C1308Mo2) o63E2).c;
                    }
                    if (!z5) {
                        enumC2433Xk5 = enumC2433Xk6;
                    }
                    return new C3200bp2(new C2452Xo2(enumC0893Io3, str53, str57, enumC2433Xk5), SystemClock.elapsedRealtime() - j6);
                }
                break;
            case 1:
                jElapsedRealtime = c5073ip2.g0;
                c4696hQ1 = (C4696hQ1) c5073ip2.U;
                st3 = (ST2) c5073ip2.T;
                context2 = (Context) c5073ip2.S;
                c5608kp2 = (C5608kp2) c5073ip2.R;
                Gg3.i(obj4);
                abstractC5144j6 = (AbstractC5144j6) obj4;
                if (abstractC5144j6 instanceof C4610h6) {
                    c4610h6 = (C4610h6) abstractC5144j6;
                } else {
                    c4610h6 = null;
                }
                if (c4610h6 != null) {
                    break;
                }
                z = c4696hQ1.O;
                c5608kp2.getClass();
                if (z) {
                    lowerCase = "error";
                } else if (abstractC5144j6 == null) {
                    lowerCase = "timeout";
                } else if (abstractC5144j6 instanceof C4342g6) {
                    lowerCase = "agentic_off";
                } else if (abstractC5144j6 instanceof C4074f6) {
                    lowerCase = ((C4074f6) abstractC5144j6).a.name().toLowerCase(Locale.ROOT);
                } else {
                    lowerCase = "unknown";
                }
                return new C3200bp2(new C2556Yo2(lowerCase), SystemClock.elapsedRealtime() - jElapsedRealtime);
            case 2:
                jElapsedRealtime = c5073ip2.g0;
                s72 = (S72) c5073ip2.Y;
                str4 = (String) c5073ip2.X;
                str5 = (String) c5073ip2.W;
                str6 = c5073ip2.V;
                C3816e8 c3816e20 = (C3816e8) c5073ip2.U;
                C4084f8 c4084f17 = (C4084f8) c5073ip2.T;
                ST2 st12 = (ST2) c5073ip2.S;
                C5608kp2 c5608kp6 = (C5608kp2) c5073ip2.R;
                try {
                    Gg3.i(obj4);
                    c3816e9 = c3816e20;
                    str = "personal";
                    c4084f9 = c4084f17;
                    enumC2433Xk = enumC2433Xk7;
                    c5608kp3 = c5608kp6;
                    enumC2348Wo2 = enumC2348Wo17;
                    st4 = st12;
                    str2 = " ms=";
                    str3 = null;
                    obj = (C4205fb1) obj4;
                    str7 = str4;
                    j = jElapsedRealtime;
                    while (true) {
                        str9 = string2;
                        if (size > 0) {
                            i = size - 1;
                            str10 = str8;
                            if (((C0874Ik) arrayListA.get(i)).a != 1) {
                            }
                        } else {
                            str10 = str8;
                        }
                        size--;
                        string2 = str9;
                        str8 = str10;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    c3816e8 = c3816e20;
                    str = "personal";
                    c4084f9 = c4084f17;
                    enumC2433Xk = enumC2433Xk7;
                    c5608kp3 = c5608kp6;
                    enumC2348Wo2 = enumC2348Wo17;
                    st4 = st12;
                    str2 = " ms=";
                    str3 = null;
                    Object nu4 = new NU1(th);
                    str7 = str4;
                    j = jElapsedRealtime;
                    C3816e8 c3816e112 = c3816e8;
                    obj = nu4;
                    c3816e9 = c3816e112;
                    if (obj instanceof NU1) {
                        obj = str3;
                    }
                    c4205fb1 = (C4205fb1) obj;
                    if (c4205fb1 != null) {
                        string = "the owner";
                    } else {
                        string = "the owner";
                    }
                    if (c4205fb1 != null) {
                        string2 = "Maya";
                    } else {
                        string2 = "Maya";
                    }
                    Set set4 = AbstractC1620Po2.a;
                    C5321jl c5321jl5 = C5321jl.a;
                    arrayListA = C5321jl.a(st4, 18);
                    XU xu9 = xu6;
                    j2 = j;
                    List listD2 = AbstractC5868ln2.d0(st4.b, new char[]{'\n'}, 0, 6);
                    str8 = string;
                    arrayList = new ArrayList(AbstractC7088qM.r(listD2, 10));
                    it = listD2.iterator();
                    while (it.hasNext()) {
                        AbstractC0094Ax.w((String) it.next(), arrayList);
                    }
                    arrayList2 = new ArrayList();
                    while (r7.hasNext()) {
                        if (((String) obj5).length() > 0) {
                            arrayList2.add(obj5);
                        }
                    }
                    setT0 = AbstractC6552oM.t0(arrayList2);
                    size = arrayListA.size();
                    while (true) {
                        str9 = string2;
                        if (size > 0) {
                            i = size - 1;
                            str10 = str8;
                            if (((C0874Ik) arrayListA.get(i)).a != 1) {
                            }
                        } else {
                            str10 = str8;
                        }
                        size--;
                        string2 = str9;
                        str8 = str10;
                    }
                    listM0 = AbstractC6552oM.m0(10, arrayListA.subList(0, size));
                    enumC2348Wo3 = EnumC2348Wo2.NONE;
                    c5766lQ1 = new C5766lQ1();
                    c5766lQ1.O = "";
                    C0789Ho2 c0789Ho4 = C0789Ho2.a;
                    c5073ip2.R = c5608kp3;
                    c5073ip2.S = st4;
                    c5073ip2.T = c4084f9;
                    c5073ip2.U = c3816e9;
                    c5073ip2.V = str6;
                    c5073ip2.W = str5;
                    c5073ip2.X = str7;
                    c5073ip2.Y = s72;
                    str11 = str10;
                    c5073ip2.Z = str11;
                    c5073ip2.a0 = str9;
                    c5073ip2.b0 = listM0;
                    c5073ip2.c0 = enumC2348Wo3;
                    str12 = str7;
                    c5073ip2.d0 = "-";
                    c5073ip2.e0 = c5766lQ1;
                    c3816e10 = c3816e9;
                    c5073ip2.g0 = j2;
                    c5073ip2.k0 = 3;
                    serializableD = c0789Ho4.d(st4.a, c5073ip2);
                    xu = xu9;
                    if (serializableD == xu) {
                        return xu;
                    }
                    str13 = "-";
                    c5766lQ2 = c5766lQ1;
                    j3 = j2;
                    list = listM0;
                    enumC2348Wo4 = enumC2348Wo3;
                    s73 = s72;
                    str14 = str9;
                    str15 = str12;
                    str16 = str11;
                    c3816e11 = c3816e10;
                    C4084f8 c4084f18 = c4084f9;
                    obj2 = serializableD;
                    c4084f10 = c4084f18;
                    bArr = (byte[]) obj2;
                    if (bArr != null) {
                        strEncodeToString = Base64.getEncoder().encodeToString(bArr);
                        xu3 = xu;
                        yj1C = C0675Gm0.Q.C(c4084f10, C0653Gg2.s0);
                        strH = "They sent a picture with this message, but it could not be looked at. Do not guess what it shows.";
                        if (yj1C != null) {
                            list3 = list;
                            jElapsedRealtime2 = SystemClock.elapsedRealtime();
                            String str618 = st4.b;
                            c5073ip2.R = c5608kp3;
                            c5073ip2.S = st4;
                            c5073ip2.T = c4084f10;
                            c5073ip2.U = c3816e11;
                            c5073ip2.V = str6;
                            c5073ip2.W = str5;
                            c5073ip2.X = str15;
                            c5073ip2.Y = s73;
                            c5073ip2.Z = str16;
                            c5073ip2.a0 = str14;
                            c4084f13 = c4084f10;
                            c5073ip2.b0 = list3;
                            c3816e14 = c3816e11;
                            enumC2348Wo7 = enumC2348Wo2;
                            c5073ip2.c0 = enumC2348Wo7;
                            c5073ip2.d0 = "They sent a picture with this message, but it could not be looked at. Do not guess what it shows.";
                            c5073ip2.e0 = c5766lQ2;
                            c5073ip2.f0 = strEncodeToString;
                            c5766lQ5 = c5766lQ2;
                            str26 = str15;
                            c5073ip2.g0 = j3;
                            c5073ip2.h0 = jElapsedRealtime2;
                            c5073ip2.k0 = 4;
                            objA = c5608kp3.a(yj1C, strEncodeToString, str618, c5073ip2);
                            xu4 = xu3;
                            if (objA == xu4) {
                                return xu4;
                            }
                            obj3 = objA;
                            str27 = str16;
                            str28 = str6;
                            list = list3;
                            c3816e13 = c3816e14;
                            c4084f14 = c4084f13;
                            str29 = str26;
                            str30 = strEncodeToString;
                            enumC2348Wo9 = enumC2348Wo7;
                            st6 = st4;
                            c5608kp5 = c5608kp3;
                            c5766lQ4 = c5766lQ5;
                            dr0 = (DR0) obj3;
                            File file5 = AbstractC3806e6.a;
                            c5608kp5.getClass();
                            z3 = dr0 instanceof BR0;
                            if (z3) {
                                str49 = "seen";
                                c5608kp3 = c5608kp5;
                            } else {
                                c5608kp3 = c5608kp5;
                                if (dr0 instanceof AR0) {
                                    str49 = "refused";
                                } else {
                                    if (dr0 instanceof C9520zR0) {
                                        throw new C6288nN();
                                    }
                                    str49 = "missed";
                                }
                            }
                            String str619 = str49;
                            long jElapsedRealtime8 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                            strEncodeToString = str30;
                            S72 s711 = s73;
                            StringBuilder sb4 = new StringBuilder("SUPPORT image look=");
                            sb4.append(str619);
                            str2 = str2;
                            sb4.append(str2);
                            sb4.append(jElapsedRealtime8);
                            AbstractC3806e6.c(sb4.toString());
                            if (z3) {
                                EnumC2348Wo2 enumC2348Wo111 = EnumC2348Wo2.EYES;
                                String str6110 = ((BR0) dr0).a;
                                c5766lQ4.O = str6110;
                                strH = AbstractC1329Mu.h("They sent a picture with this message. A model that can see looked at it and described it as: ", str6110);
                                enumC2348Wo8 = enumC2348Wo111;
                            } else {
                                enumC2348Wo8 = enumC2348Wo9;
                            }
                            str16 = str27;
                            str15 = str29;
                            str6 = str28;
                            c4084f12 = c4084f14;
                            s73 = s711;
                        } else {
                            C3816e8 c3816e113 = c3816e11;
                            C5766lQ1 c5766lQ10 = c5766lQ2;
                            enumC2348Wo7 = enumC2348Wo2;
                            xu4 = xu3;
                            enumC2348Wo8 = enumC2348Wo7;
                            c3816e13 = c3816e113;
                            c4084f12 = c4084f10;
                            st6 = st4;
                            c5766lQ4 = c5766lQ10;
                        }
                        enumC2348Wo12 = enumC2348Wo8;
                        if (enumC2348Wo8 == enumC2348Wo7) {
                            enumC2348Wo5 = enumC2348Wo7;
                            list2 = list;
                            c5608kp4 = c5608kp3;
                            j4 = j3;
                            str25 = str16;
                            enumC2348Wo6 = enumC2348Wo12;
                            str22 = null;
                            ST2 st13 = st6;
                            c4084f11 = c4084f12;
                            st5 = st13;
                            C3816e8 c3816e114 = c3816e13;
                            xu2 = xu4;
                            str20 = str6;
                            str24 = str5;
                            s74 = s73;
                            c5766lQ3 = c5766lQ4;
                            str23 = str15;
                            str19 = str14;
                            str21 = strH;
                            c3816e12 = c3816e114;
                        } else {
                            enumC2348Wo5 = enumC2348Wo7;
                            list2 = list;
                            c5608kp4 = c5608kp3;
                            j4 = j3;
                            str25 = str16;
                            enumC2348Wo6 = enumC2348Wo12;
                            str22 = null;
                            ST2 st14 = st6;
                            c4084f11 = c4084f12;
                            st5 = st14;
                            C3816e8 c3816e115 = c3816e13;
                            xu2 = xu4;
                            str20 = str6;
                            str24 = str5;
                            s74 = s73;
                            c5766lQ3 = c5766lQ4;
                            str23 = str15;
                            str19 = str14;
                            str21 = strH;
                            c3816e12 = c3816e115;
                        }
                    } else {
                        c4084f11 = c4084f10;
                        C5766lQ1 c5766lQ11 = c5766lQ2;
                        String str6111 = str15;
                        xu2 = xu;
                        str19 = str14;
                        st5 = st4;
                        str20 = str6;
                        str21 = str13;
                        list2 = list;
                        c3816e12 = c3816e11;
                        j4 = j3;
                        str22 = null;
                        str23 = str6111;
                        enumC2348Wo5 = enumC2348Wo2;
                        str24 = str5;
                        c5608kp4 = c5608kp3;
                        s74 = s73;
                        str25 = str16;
                        enumC2348Wo6 = enumC2348Wo4;
                        c5766lQ3 = c5766lQ11;
                    }
                    sb = new StringBuilder();
                    enumC2348Wo10 = enumC2348Wo6;
                    sb.append(st5.b);
                    arrayList3 = new ArrayList();
                    while (r31.hasNext()) {
                        S72 s712 = s74;
                        String str6112 = str23;
                        String str6113 = str24;
                        if (((C0874Ik) obj6).a == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            arrayList3.add(obj6);
                        }
                        str24 = str6113;
                        s74 = s712;
                        str23 = str6112;
                    }
                    str31 = str23;
                    s75 = s74;
                    str32 = str24;
                    while (r7.hasNext()) {
                        sb.append('\n');
                        sb.append(c0874Ik.b);
                    }
                    if (((CharSequence) c5766lQ3.O).length() > 0) {
                        sb.append('\n');
                        sb.append((String) c5766lQ3.O);
                    }
                    string3 = sb.toString();
                    strG = NK.g(c3816e12.a("supportSystem", new C5911ly1("owner", str25), new C5911ly1("assistant", str19)), "\n\n", c3816e12.b("supportKb"));
                    jElapsedRealtime3 = 75000 - (SystemClock.elapsedRealtime() - j4);
                    if (jElapsedRealtime3 >= 10000) {
                        String strD5 = d(c3816e12, st5, list2, str25, str19, str21);
                        c5073ip2.R = st5;
                        c5073ip2.S = c3816e12;
                        c5073ip2.T = str20;
                        c5073ip2.U = str32;
                        c5073ip2.V = str31;
                        st7 = st5;
                        c5073ip2.W = s75;
                        c5073ip2.X = str25;
                        c5073ip2.Y = str19;
                        c5073ip2.Z = list2;
                        c5073ip2.a0 = enumC2348Wo10;
                        c5073ip2.b0 = str21;
                        str41 = str22;
                        c5073ip2.c0 = str41;
                        c5073ip2.d0 = string3;
                        c5073ip2.e0 = strG;
                        list5 = list2;
                        c5073ip2.f0 = enumC2433Xk;
                        c5073ip2.g0 = j4;
                        c5073ip2.k0 = 5;
                        str36 = str32;
                        str42 = str21;
                        str43 = str2;
                        j5 = j4;
                        str33 = str;
                        str44 = str20;
                        enumC2348Wo11 = enumC2348Wo5;
                        str40 = strG;
                        objB = c5608kp4.b(c4084f11, strG, strD5, str41, jElapsedRealtime3, c5073ip2);
                        xu5 = xu2;
                        if (objB == xu5) {
                            return xu5;
                        }
                        str45 = str41;
                        str46 = str19;
                        str35 = string3;
                        str47 = str44;
                        enumC2433Xk3 = enumC2433Xk;
                        str38 = str42;
                        str48 = str31;
                        s76 = s75;
                        list4 = list5;
                        c8532vk = (AbstractC9604zk) objB;
                        if (c8532vk instanceof C9336yk) {
                            c9336yk = (C9336yk) c8532vk;
                        } else {
                            c9336yk = null;
                        }
                        if (c9336yk != null) {
                            str58 = c9336yk.a;
                        } else {
                            str58 = null;
                        }
                        if (str45 != null) {
                            c8532vk = new C8532vk("vision_echo");
                        }
                        o63E = e(str35, str48, str47, str46, c8532vk);
                        if (o63E instanceof C1412No2) {
                            C1412No2 c1412No6 = (C1412No2) o63E;
                            return new C3200bp2(new C2660Zo2(c1412No6.c, c1412No6.d, c1412No6.e, c1412No6.f, enumC2433Xk, enumC2348Wo10, str47), SystemClock.elapsedRealtime() - j5);
                        }
                        if (o63E instanceof C1516Oo2) {
                            return new C3200bp2(new C2932ap2(str33, ((C1516Oo2) o63E).c), SystemClock.elapsedRealtime() - j5);
                        }
                        if (o63E instanceof C1308Mo2) {
                            C1308Mo2 c1308Mo4 = (C1308Mo2) o63E;
                            if (c8532vk instanceof C8532vk) {
                                c8532vk2 = (C8532vk) c8532vk;
                            } else {
                                c8532vk2 = null;
                            }
                            if (c8532vk2 != null) {
                                strE = null;
                            } else {
                                strE = null;
                            }
                            if (strE == null) {
                                strE = str60;
                            }
                            File file6 = AbstractC3806e6.a;
                            EnumC0893Io2 enumC0893Io6 = c1308Mo4.c;
                            String str6114 = str47;
                            AbstractC3806e6.c("SUPPORT agentic gave no reply why=" + enumC0893Io6.O + strE + str43 + (SystemClock.elapsedRealtime() - j5) + " - trying the helper");
                            str34 = str46;
                            str39 = str48;
                            str37 = str6114;
                            enumC0893Io2 = enumC0893Io6;
                        } else {
                            String str6115 = str47;
                            str34 = str46;
                            str39 = str48;
                            str37 = str6115;
                            enumC0893Io2 = null;
                        }
                        enumC2433Xk2 = enumC2433Xk3;
                    } else {
                        str33 = str;
                        enumC2348Wo11 = enumC2348Wo5;
                        xu5 = xu2;
                        String str72 = str20;
                        enumC2348Wo18 = enumC2348Wo18;
                        list4 = list2;
                        str34 = str19;
                        c3816e12 = c3816e12;
                        str25 = str25;
                        str35 = string3;
                        str36 = str32;
                        st7 = st5;
                        str37 = str72;
                        str38 = str21;
                        j5 = j4;
                        str39 = str31;
                        s76 = s75;
                        enumC2348Wo10 = enumC2348Wo10;
                        str40 = strG;
                        enumC2433Xk2 = null;
                        enumC0893Io2 = null;
                    }
                    if (90000 - (SystemClock.elapsedRealtime() - j5) < 15000) {
                        if (enumC0893Io2 == null) {
                            enumC0893Io2 = EnumC0893Io2.TIMEOUT;
                        }
                        return new C3200bp2(new C2452Xo2(enumC0893Io2, str36, str37, enumC2433Xk2), SystemClock.elapsedRealtime() - j5);
                    }
                    if (enumC2348Wo10 == enumC2348Wo18) {
                        enumC2348Wo13 = enumC2348Wo11;
                    } else {
                        enumC2348Wo13 = enumC2348Wo10;
                    }
                    if (enumC2348Wo10 == enumC2348Wo18) {
                        str38 = "They sent a picture with this message, but it could not be looked at. Do not guess what it shows.";
                    }
                    String strD6 = d(c3816e12, st7, list4, str25, str34, str38);
                    C5321jl c5321jl6 = C5321jl.a;
                    long jElapsedRealtime9 = 90000 - (SystemClock.elapsedRealtime() - j5);
                    c5073ip2.R = str37;
                    c5073ip2.S = str36;
                    c5073ip2.T = str39;
                    c5073ip2.U = str34;
                    c5073ip2.V = str35;
                    c5073ip2.W = enumC2433Xk2;
                    c5073ip2.X = enumC0893Io2;
                    c5073ip2.Y = enumC2348Wo13;
                    enumC2348Wo14 = enumC2348Wo13;
                    c5073ip2.Z = null;
                    c5073ip2.a0 = null;
                    c5073ip2.b0 = null;
                    c5073ip2.c0 = null;
                    c5073ip2.d0 = null;
                    c5073ip2.e0 = null;
                    c5073ip2.f0 = null;
                    c5073ip2.g0 = j5;
                    c5073ip2.k0 = 6;
                    str50 = str36;
                    str51 = str39;
                    str52 = str34;
                    enumC2433Xk4 = enumC2433Xk2;
                    objC = c5321jl6.c(s76, str40, strD6, jElapsedRealtime9, c5073ip2);
                    if (objC == xu5) {
                        return xu5;
                    }
                    str53 = str50;
                    enumC2433Xk5 = enumC2433Xk4;
                    obj4 = objC;
                    str54 = str35;
                    enumC0893Io3 = enumC0893Io2;
                    enumC2348Wo15 = enumC2348Wo14;
                    str55 = str52;
                    str56 = str51;
                    str57 = str37;
                    j6 = j5;
                    abstractC9604zk = (AbstractC9604zk) obj4;
                    o63E2 = e(str54, str56, str57, str55, abstractC9604zk);
                    z4 = o63E2 instanceof C1412No2;
                    enumC2433Xk6 = EnumC2433Xk.HELPER;
                    if (z4) {
                        C1412No2 c1412No7 = (C1412No2) o63E2;
                        return new C3200bp2(new C2660Zo2(c1412No7.c, c1412No7.d, c1412No7.e, c1412No7.f, enumC2433Xk6, enumC2348Wo15, str57), SystemClock.elapsedRealtime() - j6);
                    }
                    if (o63E2 instanceof C1516Oo2) {
                        return new C3200bp2(new C2932ap2(str33, ((C1516Oo2) o63E2).c), SystemClock.elapsedRealtime() - j6);
                    }
                    if (o63E2 instanceof C1308Mo2) {
                        throw new C6288nN();
                    }
                    z5 = abstractC9604zk instanceof C8800wk;
                    if (!z5) {
                        enumC0893Io3 = null;
                    }
                    if (enumC0893Io3 == null) {
                        enumC0893Io3 = ((C1308Mo2) o63E2).c;
                    }
                    if (!z5) {
                        enumC2433Xk5 = enumC2433Xk6;
                    }
                    return new C3200bp2(new C2452Xo2(enumC0893Io3, str53, str57, enumC2433Xk5), SystemClock.elapsedRealtime() - j6);
                }
                if (obj instanceof NU1) {
                    obj = str3;
                }
                c4205fb1 = (C4205fb1) obj;
                if (c4205fb1 != null) {
                    string = "the owner";
                } else {
                    string = "the owner";
                }
                if (c4205fb1 != null) {
                    string2 = "Maya";
                } else {
                    string2 = "Maya";
                }
                Set set5 = AbstractC1620Po2.a;
                C5321jl c5321jl7 = C5321jl.a;
                arrayListA = C5321jl.a(st4, 18);
                XU xu10 = xu6;
                j2 = j;
                List listD3 = AbstractC5868ln2.d0(st4.b, new char[]{'\n'}, 0, 6);
                str8 = string;
                arrayList = new ArrayList(AbstractC7088qM.r(listD3, 10));
                it = listD3.iterator();
                while (it.hasNext()) {
                    AbstractC0094Ax.w((String) it.next(), arrayList);
                }
                arrayList2 = new ArrayList();
                while (r7.hasNext()) {
                    if (((String) obj5).length() > 0) {
                        arrayList2.add(obj5);
                    }
                }
                setT0 = AbstractC6552oM.t0(arrayList2);
                size = arrayListA.size();
                listM0 = AbstractC6552oM.m0(10, arrayListA.subList(0, size));
                enumC2348Wo3 = EnumC2348Wo2.NONE;
                c5766lQ1 = new C5766lQ1();
                c5766lQ1.O = "";
                C0789Ho2 c0789Ho5 = C0789Ho2.a;
                c5073ip2.R = c5608kp3;
                c5073ip2.S = st4;
                c5073ip2.T = c4084f9;
                c5073ip2.U = c3816e9;
                c5073ip2.V = str6;
                c5073ip2.W = str5;
                c5073ip2.X = str7;
                c5073ip2.Y = s72;
                str11 = str10;
                c5073ip2.Z = str11;
                c5073ip2.a0 = str9;
                c5073ip2.b0 = listM0;
                c5073ip2.c0 = enumC2348Wo3;
                str12 = str7;
                c5073ip2.d0 = "-";
                c5073ip2.e0 = c5766lQ1;
                c3816e10 = c3816e9;
                c5073ip2.g0 = j2;
                c5073ip2.k0 = 3;
                serializableD = c0789Ho5.d(st4.a, c5073ip2);
                xu = xu10;
                if (serializableD == xu) {
                    return xu;
                }
                str13 = "-";
                c5766lQ2 = c5766lQ1;
                j3 = j2;
                list = listM0;
                enumC2348Wo4 = enumC2348Wo3;
                s73 = s72;
                str14 = str9;
                str15 = str12;
                str16 = str11;
                c3816e11 = c3816e10;
                C4084f8 c4084f19 = c4084f9;
                obj2 = serializableD;
                c4084f10 = c4084f19;
                bArr = (byte[]) obj2;
                if (bArr != null) {
                    strEncodeToString = Base64.getEncoder().encodeToString(bArr);
                    xu3 = xu;
                    yj1C = C0675Gm0.Q.C(c4084f10, C0653Gg2.s0);
                    strH = "They sent a picture with this message, but it could not be looked at. Do not guess what it shows.";
                    if (yj1C != null) {
                        list3 = list;
                        jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        String str6116 = st4.b;
                        c5073ip2.R = c5608kp3;
                        c5073ip2.S = st4;
                        c5073ip2.T = c4084f10;
                        c5073ip2.U = c3816e11;
                        c5073ip2.V = str6;
                        c5073ip2.W = str5;
                        c5073ip2.X = str15;
                        c5073ip2.Y = s73;
                        c5073ip2.Z = str16;
                        c5073ip2.a0 = str14;
                        c4084f13 = c4084f10;
                        c5073ip2.b0 = list3;
                        c3816e14 = c3816e11;
                        enumC2348Wo7 = enumC2348Wo2;
                        c5073ip2.c0 = enumC2348Wo7;
                        c5073ip2.d0 = "They sent a picture with this message, but it could not be looked at. Do not guess what it shows.";
                        c5073ip2.e0 = c5766lQ2;
                        c5073ip2.f0 = strEncodeToString;
                        c5766lQ5 = c5766lQ2;
                        str26 = str15;
                        c5073ip2.g0 = j3;
                        c5073ip2.h0 = jElapsedRealtime2;
                        c5073ip2.k0 = 4;
                        objA = c5608kp3.a(yj1C, strEncodeToString, str6116, c5073ip2);
                        xu4 = xu3;
                        if (objA == xu4) {
                            return xu4;
                        }
                        obj3 = objA;
                        str27 = str16;
                        str28 = str6;
                        list = list3;
                        c3816e13 = c3816e14;
                        c4084f14 = c4084f13;
                        str29 = str26;
                        str30 = strEncodeToString;
                        enumC2348Wo9 = enumC2348Wo7;
                        st6 = st4;
                        c5608kp5 = c5608kp3;
                        c5766lQ4 = c5766lQ5;
                        dr0 = (DR0) obj3;
                        File file7 = AbstractC3806e6.a;
                        c5608kp5.getClass();
                        z3 = dr0 instanceof BR0;
                        if (z3) {
                            str49 = "seen";
                            c5608kp3 = c5608kp5;
                        } else {
                            c5608kp3 = c5608kp5;
                            if (dr0 instanceof AR0) {
                                str49 = "refused";
                            } else {
                                if (dr0 instanceof C9520zR0) {
                                    throw new C6288nN();
                                }
                                str49 = "missed";
                            }
                        }
                        String str6117 = str49;
                        long jElapsedRealtime10 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                        strEncodeToString = str30;
                        S72 s713 = s73;
                        StringBuilder sb5 = new StringBuilder("SUPPORT image look=");
                        sb5.append(str6117);
                        str2 = str2;
                        sb5.append(str2);
                        sb5.append(jElapsedRealtime10);
                        AbstractC3806e6.c(sb5.toString());
                        if (z3) {
                            EnumC2348Wo2 enumC2348Wo112 = EnumC2348Wo2.EYES;
                            String str6118 = ((BR0) dr0).a;
                            c5766lQ4.O = str6118;
                            strH = AbstractC1329Mu.h("They sent a picture with this message. A model that can see looked at it and described it as: ", str6118);
                            enumC2348Wo8 = enumC2348Wo112;
                        } else {
                            enumC2348Wo8 = enumC2348Wo9;
                        }
                        str16 = str27;
                        str15 = str29;
                        str6 = str28;
                        c4084f12 = c4084f14;
                        s73 = s713;
                    } else {
                        C3816e8 c3816e116 = c3816e11;
                        C5766lQ1 c5766lQ12 = c5766lQ2;
                        enumC2348Wo7 = enumC2348Wo2;
                        xu4 = xu3;
                        enumC2348Wo8 = enumC2348Wo7;
                        c3816e13 = c3816e116;
                        c4084f12 = c4084f10;
                        st6 = st4;
                        c5766lQ4 = c5766lQ12;
                    }
                    enumC2348Wo12 = enumC2348Wo8;
                    if (enumC2348Wo8 == enumC2348Wo7) {
                        enumC2348Wo5 = enumC2348Wo7;
                        list2 = list;
                        c5608kp4 = c5608kp3;
                        j4 = j3;
                        str25 = str16;
                        enumC2348Wo6 = enumC2348Wo12;
                        str22 = null;
                        ST2 st15 = st6;
                        c4084f11 = c4084f12;
                        st5 = st15;
                        C3816e8 c3816e117 = c3816e13;
                        xu2 = xu4;
                        str20 = str6;
                        str24 = str5;
                        s74 = s73;
                        c5766lQ3 = c5766lQ4;
                        str23 = str15;
                        str19 = str14;
                        str21 = strH;
                        c3816e12 = c3816e117;
                    } else {
                        enumC2348Wo5 = enumC2348Wo7;
                        list2 = list;
                        c5608kp4 = c5608kp3;
                        j4 = j3;
                        str25 = str16;
                        enumC2348Wo6 = enumC2348Wo12;
                        str22 = null;
                        ST2 st16 = st6;
                        c4084f11 = c4084f12;
                        st5 = st16;
                        C3816e8 c3816e118 = c3816e13;
                        xu2 = xu4;
                        str20 = str6;
                        str24 = str5;
                        s74 = s73;
                        c5766lQ3 = c5766lQ4;
                        str23 = str15;
                        str19 = str14;
                        str21 = strH;
                        c3816e12 = c3816e118;
                    }
                } else {
                    c4084f11 = c4084f10;
                    C5766lQ1 c5766lQ13 = c5766lQ2;
                    String str6119 = str15;
                    xu2 = xu;
                    str19 = str14;
                    st5 = st4;
                    str20 = str6;
                    str21 = str13;
                    list2 = list;
                    c3816e12 = c3816e11;
                    j4 = j3;
                    str22 = null;
                    str23 = str6119;
                    enumC2348Wo5 = enumC2348Wo2;
                    str24 = str5;
                    c5608kp4 = c5608kp3;
                    s74 = s73;
                    str25 = str16;
                    enumC2348Wo6 = enumC2348Wo4;
                    c5766lQ3 = c5766lQ13;
                }
                sb = new StringBuilder();
                enumC2348Wo10 = enumC2348Wo6;
                sb.append(st5.b);
                arrayList3 = new ArrayList();
                while (r31.hasNext()) {
                    S72 s714 = s74;
                    String str61110 = str23;
                    String str61111 = str24;
                    if (((C0874Ik) obj6).a == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        arrayList3.add(obj6);
                    }
                    str24 = str61111;
                    s74 = s714;
                    str23 = str61110;
                }
                str31 = str23;
                s75 = s74;
                str32 = str24;
                while (r7.hasNext()) {
                    sb.append('\n');
                    sb.append(c0874Ik.b);
                }
                if (((CharSequence) c5766lQ3.O).length() > 0) {
                    sb.append('\n');
                    sb.append((String) c5766lQ3.O);
                }
                string3 = sb.toString();
                strG = NK.g(c3816e12.a("supportSystem", new C5911ly1("owner", str25), new C5911ly1("assistant", str19)), "\n\n", c3816e12.b("supportKb"));
                jElapsedRealtime3 = 75000 - (SystemClock.elapsedRealtime() - j4);
                if (jElapsedRealtime3 >= 10000) {
                    String strD7 = d(c3816e12, st5, list2, str25, str19, str21);
                    c5073ip2.R = st5;
                    c5073ip2.S = c3816e12;
                    c5073ip2.T = str20;
                    c5073ip2.U = str32;
                    c5073ip2.V = str31;
                    st7 = st5;
                    c5073ip2.W = s75;
                    c5073ip2.X = str25;
                    c5073ip2.Y = str19;
                    c5073ip2.Z = list2;
                    c5073ip2.a0 = enumC2348Wo10;
                    c5073ip2.b0 = str21;
                    str41 = str22;
                    c5073ip2.c0 = str41;
                    c5073ip2.d0 = string3;
                    c5073ip2.e0 = strG;
                    list5 = list2;
                    c5073ip2.f0 = enumC2433Xk;
                    c5073ip2.g0 = j4;
                    c5073ip2.k0 = 5;
                    str36 = str32;
                    str42 = str21;
                    str43 = str2;
                    j5 = j4;
                    str33 = str;
                    str44 = str20;
                    enumC2348Wo11 = enumC2348Wo5;
                    str40 = strG;
                    objB = c5608kp4.b(c4084f11, strG, strD7, str41, jElapsedRealtime3, c5073ip2);
                    xu5 = xu2;
                    if (objB == xu5) {
                        return xu5;
                    }
                    str45 = str41;
                    str46 = str19;
                    str35 = string3;
                    str47 = str44;
                    enumC2433Xk3 = enumC2433Xk;
                    str38 = str42;
                    str48 = str31;
                    s76 = s75;
                    list4 = list5;
                    c8532vk = (AbstractC9604zk) objB;
                    if (c8532vk instanceof C9336yk) {
                        c9336yk = (C9336yk) c8532vk;
                    } else {
                        c9336yk = null;
                    }
                    if (c9336yk != null) {
                        str58 = c9336yk.a;
                    } else {
                        str58 = null;
                    }
                    if (str45 != null) {
                        c8532vk = new C8532vk("vision_echo");
                    }
                    o63E = e(str35, str48, str47, str46, c8532vk);
                    if (o63E instanceof C1412No2) {
                        C1412No2 c1412No8 = (C1412No2) o63E;
                        return new C3200bp2(new C2660Zo2(c1412No8.c, c1412No8.d, c1412No8.e, c1412No8.f, enumC2433Xk, enumC2348Wo10, str47), SystemClock.elapsedRealtime() - j5);
                    }
                    if (o63E instanceof C1516Oo2) {
                        return new C3200bp2(new C2932ap2(str33, ((C1516Oo2) o63E).c), SystemClock.elapsedRealtime() - j5);
                    }
                    if (o63E instanceof C1308Mo2) {
                        C1308Mo2 c1308Mo5 = (C1308Mo2) o63E;
                        if (c8532vk instanceof C8532vk) {
                            c8532vk2 = (C8532vk) c8532vk;
                        } else {
                            c8532vk2 = null;
                        }
                        if (c8532vk2 != null) {
                            strE = null;
                        } else {
                            strE = null;
                        }
                        if (strE == null) {
                            strE = str60;
                        }
                        File file8 = AbstractC3806e6.a;
                        EnumC0893Io2 enumC0893Io7 = c1308Mo5.c;
                        String str61112 = str47;
                        AbstractC3806e6.c("SUPPORT agentic gave no reply why=" + enumC0893Io7.O + strE + str43 + (SystemClock.elapsedRealtime() - j5) + " - trying the helper");
                        str34 = str46;
                        str39 = str48;
                        str37 = str61112;
                        enumC0893Io2 = enumC0893Io7;
                    } else {
                        String str61113 = str47;
                        str34 = str46;
                        str39 = str48;
                        str37 = str61113;
                        enumC0893Io2 = null;
                    }
                    enumC2433Xk2 = enumC2433Xk3;
                } else {
                    str33 = str;
                    enumC2348Wo11 = enumC2348Wo5;
                    xu5 = xu2;
                    String str73 = str20;
                    enumC2348Wo18 = enumC2348Wo18;
                    list4 = list2;
                    str34 = str19;
                    c3816e12 = c3816e12;
                    str25 = str25;
                    str35 = string3;
                    str36 = str32;
                    st7 = st5;
                    str37 = str73;
                    str38 = str21;
                    j5 = j4;
                    str39 = str31;
                    s76 = s75;
                    enumC2348Wo10 = enumC2348Wo10;
                    str40 = strG;
                    enumC2433Xk2 = null;
                    enumC0893Io2 = null;
                }
                if (90000 - (SystemClock.elapsedRealtime() - j5) < 15000) {
                    if (enumC0893Io2 == null) {
                        enumC0893Io2 = EnumC0893Io2.TIMEOUT;
                    }
                    return new C3200bp2(new C2452Xo2(enumC0893Io2, str36, str37, enumC2433Xk2), SystemClock.elapsedRealtime() - j5);
                }
                if (enumC2348Wo10 == enumC2348Wo18) {
                    enumC2348Wo13 = enumC2348Wo11;
                } else {
                    enumC2348Wo13 = enumC2348Wo10;
                }
                if (enumC2348Wo10 == enumC2348Wo18) {
                    str38 = "They sent a picture with this message, but it could not be looked at. Do not guess what it shows.";
                }
                String strD8 = d(c3816e12, st7, list4, str25, str34, str38);
                C5321jl c5321jl8 = C5321jl.a;
                long jElapsedRealtime11 = 90000 - (SystemClock.elapsedRealtime() - j5);
                c5073ip2.R = str37;
                c5073ip2.S = str36;
                c5073ip2.T = str39;
                c5073ip2.U = str34;
                c5073ip2.V = str35;
                c5073ip2.W = enumC2433Xk2;
                c5073ip2.X = enumC0893Io2;
                c5073ip2.Y = enumC2348Wo13;
                enumC2348Wo14 = enumC2348Wo13;
                c5073ip2.Z = null;
                c5073ip2.a0 = null;
                c5073ip2.b0 = null;
                c5073ip2.c0 = null;
                c5073ip2.d0 = null;
                c5073ip2.e0 = null;
                c5073ip2.f0 = null;
                c5073ip2.g0 = j5;
                c5073ip2.k0 = 6;
                str50 = str36;
                str51 = str39;
                str52 = str34;
                enumC2433Xk4 = enumC2433Xk2;
                objC = c5321jl8.c(s76, str40, strD8, jElapsedRealtime11, c5073ip2);
                if (objC == xu5) {
                    return xu5;
                }
                str53 = str50;
                enumC2433Xk5 = enumC2433Xk4;
                obj4 = objC;
                str54 = str35;
                enumC0893Io3 = enumC0893Io2;
                enumC2348Wo15 = enumC2348Wo14;
                str55 = str52;
                str56 = str51;
                str57 = str37;
                j6 = j5;
                abstractC9604zk = (AbstractC9604zk) obj4;
                o63E2 = e(str54, str56, str57, str55, abstractC9604zk);
                z4 = o63E2 instanceof C1412No2;
                enumC2433Xk6 = EnumC2433Xk.HELPER;
                if (z4) {
                    C1412No2 c1412No9 = (C1412No2) o63E2;
                    return new C3200bp2(new C2660Zo2(c1412No9.c, c1412No9.d, c1412No9.e, c1412No9.f, enumC2433Xk6, enumC2348Wo15, str57), SystemClock.elapsedRealtime() - j6);
                }
                if (o63E2 instanceof C1516Oo2) {
                    return new C3200bp2(new C2932ap2(str33, ((C1516Oo2) o63E2).c), SystemClock.elapsedRealtime() - j6);
                }
                if (o63E2 instanceof C1308Mo2) {
                    throw new C6288nN();
                }
                z5 = abstractC9604zk instanceof C8800wk;
                if (!z5) {
                    enumC0893Io3 = null;
                }
                if (enumC0893Io3 == null) {
                    enumC0893Io3 = ((C1308Mo2) o63E2).c;
                }
                if (!z5) {
                    enumC2433Xk5 = enumC2433Xk6;
                }
                return new C3200bp2(new C2452Xo2(enumC0893Io3, str53, str57, enumC2433Xk5), SystemClock.elapsedRealtime() - j6);
            case 3:
                long j7 = c5073ip2.g0;
                C5766lQ1 c5766lQ14 = (C5766lQ1) c5073ip2.e0;
                String str74 = c5073ip2.d0;
                EnumC2348Wo2 enumC2348Wo20 = (EnumC2348Wo2) c5073ip2.c0;
                List list6 = (List) c5073ip2.b0;
                String str75 = (String) c5073ip2.a0;
                String str76 = (String) c5073ip2.Z;
                S72 s715 = (S72) c5073ip2.Y;
                String str77 = (String) c5073ip2.X;
                String str78 = (String) c5073ip2.W;
                String str79 = c5073ip2.V;
                C3816e8 c3816e21 = (C3816e8) c5073ip2.U;
                C4084f8 c4084f20 = (C4084f8) c5073ip2.T;
                ST2 st17 = (ST2) c5073ip2.S;
                C5608kp2 c5608kp7 = (C5608kp2) c5073ip2.R;
                Gg3.i(obj4);
                j3 = j7;
                xu = xu6;
                s73 = s715;
                str16 = str76;
                str13 = str74;
                str = "personal";
                str15 = str77;
                obj2 = obj4;
                enumC2433Xk = enumC2433Xk7;
                c3816e11 = c3816e21;
                c5608kp3 = c5608kp7;
                c4084f10 = c4084f20;
                c5766lQ2 = c5766lQ14;
                enumC2348Wo4 = enumC2348Wo20;
                str14 = str75;
                str6 = str79;
                enumC2348Wo2 = enumC2348Wo17;
                st4 = st17;
                str2 = " ms=";
                list = list6;
                str5 = str78;
                bArr = (byte[]) obj2;
                if (bArr != null) {
                    strEncodeToString = Base64.getEncoder().encodeToString(bArr);
                    xu3 = xu;
                    yj1C = C0675Gm0.Q.C(c4084f10, C0653Gg2.s0);
                    strH = "They sent a picture with this message, but it could not be looked at. Do not guess what it shows.";
                    if (yj1C != null) {
                        list3 = list;
                        jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        String str61114 = st4.b;
                        c5073ip2.R = c5608kp3;
                        c5073ip2.S = st4;
                        c5073ip2.T = c4084f10;
                        c5073ip2.U = c3816e11;
                        c5073ip2.V = str6;
                        c5073ip2.W = str5;
                        c5073ip2.X = str15;
                        c5073ip2.Y = s73;
                        c5073ip2.Z = str16;
                        c5073ip2.a0 = str14;
                        c4084f13 = c4084f10;
                        c5073ip2.b0 = list3;
                        c3816e14 = c3816e11;
                        enumC2348Wo7 = enumC2348Wo2;
                        c5073ip2.c0 = enumC2348Wo7;
                        c5073ip2.d0 = "They sent a picture with this message, but it could not be looked at. Do not guess what it shows.";
                        c5073ip2.e0 = c5766lQ2;
                        c5073ip2.f0 = strEncodeToString;
                        c5766lQ5 = c5766lQ2;
                        str26 = str15;
                        c5073ip2.g0 = j3;
                        c5073ip2.h0 = jElapsedRealtime2;
                        c5073ip2.k0 = 4;
                        objA = c5608kp3.a(yj1C, strEncodeToString, str61114, c5073ip2);
                        xu4 = xu3;
                        if (objA == xu4) {
                            return xu4;
                        }
                        obj3 = objA;
                        str27 = str16;
                        str28 = str6;
                        list = list3;
                        c3816e13 = c3816e14;
                        c4084f14 = c4084f13;
                        str29 = str26;
                        str30 = strEncodeToString;
                        enumC2348Wo9 = enumC2348Wo7;
                        st6 = st4;
                        c5608kp5 = c5608kp3;
                        c5766lQ4 = c5766lQ5;
                        dr0 = (DR0) obj3;
                        File file9 = AbstractC3806e6.a;
                        c5608kp5.getClass();
                        z3 = dr0 instanceof BR0;
                        if (z3) {
                            str49 = "seen";
                            c5608kp3 = c5608kp5;
                        } else {
                            c5608kp3 = c5608kp5;
                            if (dr0 instanceof AR0) {
                                str49 = "refused";
                            } else {
                                if (dr0 instanceof C9520zR0) {
                                    throw new C6288nN();
                                }
                                str49 = "missed";
                            }
                        }
                        String str61115 = str49;
                        long jElapsedRealtime12 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                        strEncodeToString = str30;
                        S72 s716 = s73;
                        StringBuilder sb6 = new StringBuilder("SUPPORT image look=");
                        sb6.append(str61115);
                        str2 = str2;
                        sb6.append(str2);
                        sb6.append(jElapsedRealtime12);
                        AbstractC3806e6.c(sb6.toString());
                        if (z3) {
                            EnumC2348Wo2 enumC2348Wo113 = EnumC2348Wo2.EYES;
                            String str61116 = ((BR0) dr0).a;
                            c5766lQ4.O = str61116;
                            strH = AbstractC1329Mu.h("They sent a picture with this message. A model that can see looked at it and described it as: ", str61116);
                            enumC2348Wo8 = enumC2348Wo113;
                        } else {
                            enumC2348Wo8 = enumC2348Wo9;
                        }
                        str16 = str27;
                        str15 = str29;
                        str6 = str28;
                        c4084f12 = c4084f14;
                        s73 = s716;
                    } else {
                        C3816e8 c3816e119 = c3816e11;
                        C5766lQ1 c5766lQ15 = c5766lQ2;
                        enumC2348Wo7 = enumC2348Wo2;
                        xu4 = xu3;
                        enumC2348Wo8 = enumC2348Wo7;
                        c3816e13 = c3816e119;
                        c4084f12 = c4084f10;
                        st6 = st4;
                        c5766lQ4 = c5766lQ15;
                    }
                    enumC2348Wo12 = enumC2348Wo8;
                    if (enumC2348Wo8 == enumC2348Wo7) {
                        enumC2348Wo5 = enumC2348Wo7;
                        list2 = list;
                        c5608kp4 = c5608kp3;
                        j4 = j3;
                        str25 = str16;
                        enumC2348Wo6 = enumC2348Wo12;
                        str22 = null;
                        ST2 st18 = st6;
                        c4084f11 = c4084f12;
                        st5 = st18;
                        C3816e8 c3816e1110 = c3816e13;
                        xu2 = xu4;
                        str20 = str6;
                        str24 = str5;
                        s74 = s73;
                        c5766lQ3 = c5766lQ4;
                        str23 = str15;
                        str19 = str14;
                        str21 = strH;
                        c3816e12 = c3816e1110;
                    } else {
                        enumC2348Wo5 = enumC2348Wo7;
                        list2 = list;
                        c5608kp4 = c5608kp3;
                        j4 = j3;
                        str25 = str16;
                        enumC2348Wo6 = enumC2348Wo12;
                        str22 = null;
                        ST2 st19 = st6;
                        c4084f11 = c4084f12;
                        st5 = st19;
                        C3816e8 c3816e1111 = c3816e13;
                        xu2 = xu4;
                        str20 = str6;
                        str24 = str5;
                        s74 = s73;
                        c5766lQ3 = c5766lQ4;
                        str23 = str15;
                        str19 = str14;
                        str21 = strH;
                        c3816e12 = c3816e1111;
                    }
                } else {
                    c4084f11 = c4084f10;
                    C5766lQ1 c5766lQ16 = c5766lQ2;
                    String str61117 = str15;
                    xu2 = xu;
                    str19 = str14;
                    st5 = st4;
                    str20 = str6;
                    str21 = str13;
                    list2 = list;
                    c3816e12 = c3816e11;
                    j4 = j3;
                    str22 = null;
                    str23 = str61117;
                    enumC2348Wo5 = enumC2348Wo2;
                    str24 = str5;
                    c5608kp4 = c5608kp3;
                    s74 = s73;
                    str25 = str16;
                    enumC2348Wo6 = enumC2348Wo4;
                    c5766lQ3 = c5766lQ16;
                }
                sb = new StringBuilder();
                enumC2348Wo10 = enumC2348Wo6;
                sb.append(st5.b);
                arrayList3 = new ArrayList();
                while (r31.hasNext()) {
                    S72 s717 = s74;
                    String str61118 = str23;
                    String str61119 = str24;
                    if (((C0874Ik) obj6).a == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        arrayList3.add(obj6);
                    }
                    str24 = str61119;
                    s74 = s717;
                    str23 = str61118;
                }
                str31 = str23;
                s75 = s74;
                str32 = str24;
                while (r7.hasNext()) {
                    sb.append('\n');
                    sb.append(c0874Ik.b);
                }
                if (((CharSequence) c5766lQ3.O).length() > 0) {
                    sb.append('\n');
                    sb.append((String) c5766lQ3.O);
                }
                string3 = sb.toString();
                strG = NK.g(c3816e12.a("supportSystem", new C5911ly1("owner", str25), new C5911ly1("assistant", str19)), "\n\n", c3816e12.b("supportKb"));
                jElapsedRealtime3 = 75000 - (SystemClock.elapsedRealtime() - j4);
                if (jElapsedRealtime3 >= 10000) {
                    String strD9 = d(c3816e12, st5, list2, str25, str19, str21);
                    c5073ip2.R = st5;
                    c5073ip2.S = c3816e12;
                    c5073ip2.T = str20;
                    c5073ip2.U = str32;
                    c5073ip2.V = str31;
                    st7 = st5;
                    c5073ip2.W = s75;
                    c5073ip2.X = str25;
                    c5073ip2.Y = str19;
                    c5073ip2.Z = list2;
                    c5073ip2.a0 = enumC2348Wo10;
                    c5073ip2.b0 = str21;
                    str41 = str22;
                    c5073ip2.c0 = str41;
                    c5073ip2.d0 = string3;
                    c5073ip2.e0 = strG;
                    list5 = list2;
                    c5073ip2.f0 = enumC2433Xk;
                    c5073ip2.g0 = j4;
                    c5073ip2.k0 = 5;
                    str36 = str32;
                    str42 = str21;
                    str43 = str2;
                    j5 = j4;
                    str33 = str;
                    str44 = str20;
                    enumC2348Wo11 = enumC2348Wo5;
                    str40 = strG;
                    objB = c5608kp4.b(c4084f11, strG, strD9, str41, jElapsedRealtime3, c5073ip2);
                    xu5 = xu2;
                    if (objB == xu5) {
                        return xu5;
                    }
                    str45 = str41;
                    str46 = str19;
                    str35 = string3;
                    str47 = str44;
                    enumC2433Xk3 = enumC2433Xk;
                    str38 = str42;
                    str48 = str31;
                    s76 = s75;
                    list4 = list5;
                    c8532vk = (AbstractC9604zk) objB;
                    if (c8532vk instanceof C9336yk) {
                        c9336yk = (C9336yk) c8532vk;
                    } else {
                        c9336yk = null;
                    }
                    if (c9336yk != null) {
                        str58 = c9336yk.a;
                    } else {
                        str58 = null;
                    }
                    if (str45 != null) {
                        c8532vk = new C8532vk("vision_echo");
                    }
                    o63E = e(str35, str48, str47, str46, c8532vk);
                    if (o63E instanceof C1412No2) {
                        C1412No2 c1412No10 = (C1412No2) o63E;
                        return new C3200bp2(new C2660Zo2(c1412No10.c, c1412No10.d, c1412No10.e, c1412No10.f, enumC2433Xk, enumC2348Wo10, str47), SystemClock.elapsedRealtime() - j5);
                    }
                    if (o63E instanceof C1516Oo2) {
                        return new C3200bp2(new C2932ap2(str33, ((C1516Oo2) o63E).c), SystemClock.elapsedRealtime() - j5);
                    }
                    if (o63E instanceof C1308Mo2) {
                        C1308Mo2 c1308Mo6 = (C1308Mo2) o63E;
                        if (c8532vk instanceof C8532vk) {
                            c8532vk2 = (C8532vk) c8532vk;
                        } else {
                            c8532vk2 = null;
                        }
                        if (c8532vk2 != null) {
                            strE = null;
                        } else {
                            strE = null;
                        }
                        if (strE == null) {
                            strE = str60;
                        }
                        File file10 = AbstractC3806e6.a;
                        EnumC0893Io2 enumC0893Io8 = c1308Mo6.c;
                        String str611110 = str47;
                        AbstractC3806e6.c("SUPPORT agentic gave no reply why=" + enumC0893Io8.O + strE + str43 + (SystemClock.elapsedRealtime() - j5) + " - trying the helper");
                        str34 = str46;
                        str39 = str48;
                        str37 = str611110;
                        enumC0893Io2 = enumC0893Io8;
                    } else {
                        String str611111 = str47;
                        str34 = str46;
                        str39 = str48;
                        str37 = str611111;
                        enumC0893Io2 = null;
                    }
                    enumC2433Xk2 = enumC2433Xk3;
                } else {
                    str33 = str;
                    enumC2348Wo11 = enumC2348Wo5;
                    xu5 = xu2;
                    String str710 = str20;
                    enumC2348Wo18 = enumC2348Wo18;
                    list4 = list2;
                    str34 = str19;
                    c3816e12 = c3816e12;
                    str25 = str25;
                    str35 = string3;
                    str36 = str32;
                    st7 = st5;
                    str37 = str710;
                    str38 = str21;
                    j5 = j4;
                    str39 = str31;
                    s76 = s75;
                    enumC2348Wo10 = enumC2348Wo10;
                    str40 = strG;
                    enumC2433Xk2 = null;
                    enumC0893Io2 = null;
                }
                if (90000 - (SystemClock.elapsedRealtime() - j5) < 15000) {
                    if (enumC0893Io2 == null) {
                        enumC0893Io2 = EnumC0893Io2.TIMEOUT;
                    }
                    return new C3200bp2(new C2452Xo2(enumC0893Io2, str36, str37, enumC2433Xk2), SystemClock.elapsedRealtime() - j5);
                }
                if (enumC2348Wo10 == enumC2348Wo18) {
                    enumC2348Wo13 = enumC2348Wo11;
                } else {
                    enumC2348Wo13 = enumC2348Wo10;
                }
                if (enumC2348Wo10 == enumC2348Wo18) {
                    str38 = "They sent a picture with this message, but it could not be looked at. Do not guess what it shows.";
                }
                String strD10 = d(c3816e12, st7, list4, str25, str34, str38);
                C5321jl c5321jl9 = C5321jl.a;
                long jElapsedRealtime13 = 90000 - (SystemClock.elapsedRealtime() - j5);
                c5073ip2.R = str37;
                c5073ip2.S = str36;
                c5073ip2.T = str39;
                c5073ip2.U = str34;
                c5073ip2.V = str35;
                c5073ip2.W = enumC2433Xk2;
                c5073ip2.X = enumC0893Io2;
                c5073ip2.Y = enumC2348Wo13;
                enumC2348Wo14 = enumC2348Wo13;
                c5073ip2.Z = null;
                c5073ip2.a0 = null;
                c5073ip2.b0 = null;
                c5073ip2.c0 = null;
                c5073ip2.d0 = null;
                c5073ip2.e0 = null;
                c5073ip2.f0 = null;
                c5073ip2.g0 = j5;
                c5073ip2.k0 = 6;
                str50 = str36;
                str51 = str39;
                str52 = str34;
                enumC2433Xk4 = enumC2433Xk2;
                objC = c5321jl9.c(s76, str40, strD10, jElapsedRealtime13, c5073ip2);
                if (objC == xu5) {
                    return xu5;
                }
                str53 = str50;
                enumC2433Xk5 = enumC2433Xk4;
                obj4 = objC;
                str54 = str35;
                enumC0893Io3 = enumC0893Io2;
                enumC2348Wo15 = enumC2348Wo14;
                str55 = str52;
                str56 = str51;
                str57 = str37;
                j6 = j5;
                abstractC9604zk = (AbstractC9604zk) obj4;
                o63E2 = e(str54, str56, str57, str55, abstractC9604zk);
                z4 = o63E2 instanceof C1412No2;
                enumC2433Xk6 = EnumC2433Xk.HELPER;
                if (z4) {
                    C1412No2 c1412No11 = (C1412No2) o63E2;
                    return new C3200bp2(new C2660Zo2(c1412No11.c, c1412No11.d, c1412No11.e, c1412No11.f, enumC2433Xk6, enumC2348Wo15, str57), SystemClock.elapsedRealtime() - j6);
                }
                if (o63E2 instanceof C1516Oo2) {
                    return new C3200bp2(new C2932ap2(str33, ((C1516Oo2) o63E2).c), SystemClock.elapsedRealtime() - j6);
                }
                if (o63E2 instanceof C1308Mo2) {
                    throw new C6288nN();
                }
                z5 = abstractC9604zk instanceof C8800wk;
                if (!z5) {
                    enumC0893Io3 = null;
                }
                if (enumC0893Io3 == null) {
                    enumC0893Io3 = ((C1308Mo2) o63E2).c;
                }
                if (!z5) {
                    enumC2433Xk5 = enumC2433Xk6;
                }
                return new C3200bp2(new C2452Xo2(enumC0893Io3, str53, str57, enumC2433Xk5), SystemClock.elapsedRealtime() - j6);
            case 4:
                long j8 = c5073ip2.h0;
                long j9 = c5073ip2.g0;
                String str80 = (String) c5073ip2.f0;
                C5766lQ1 c5766lQ17 = (C5766lQ1) c5073ip2.e0;
                String str81 = c5073ip2.d0;
                enumC2348Wo9 = (EnumC2348Wo2) c5073ip2.c0;
                List list7 = (List) c5073ip2.b0;
                String str82 = (String) c5073ip2.a0;
                str27 = (String) c5073ip2.Z;
                S72 s718 = (S72) c5073ip2.Y;
                str29 = (String) c5073ip2.X;
                String str83 = (String) c5073ip2.W;
                str28 = c5073ip2.V;
                c3816e13 = (C3816e8) c5073ip2.U;
                c4084f14 = (C4084f8) c5073ip2.T;
                st6 = (ST2) c5073ip2.S;
                c5608kp5 = (C5608kp2) c5073ip2.R;
                Gg3.i(obj4);
                str30 = str80;
                j3 = j9;
                s73 = s718;
                list = list7;
                str2 = " ms=";
                obj3 = obj4;
                enumC2348Wo7 = enumC2348Wo17;
                c5766lQ4 = c5766lQ17;
                str14 = str82;
                str60 = "";
                xu4 = xu6;
                strH = str81;
                str5 = str83;
                str = "personal";
                enumC2433Xk = enumC2433Xk7;
                jElapsedRealtime2 = j8;
                dr0 = (DR0) obj3;
                File file11 = AbstractC3806e6.a;
                c5608kp5.getClass();
                z3 = dr0 instanceof BR0;
                if (z3) {
                    str49 = "seen";
                    c5608kp3 = c5608kp5;
                } else {
                    c5608kp3 = c5608kp5;
                    if (dr0 instanceof AR0) {
                        str49 = "refused";
                    } else {
                        if (dr0 instanceof C9520zR0) {
                            throw new C6288nN();
                        }
                        str49 = "missed";
                    }
                }
                String str611112 = str49;
                long jElapsedRealtime14 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                strEncodeToString = str30;
                S72 s719 = s73;
                StringBuilder sb7 = new StringBuilder("SUPPORT image look=");
                sb7.append(str611112);
                str2 = str2;
                sb7.append(str2);
                sb7.append(jElapsedRealtime14);
                AbstractC3806e6.c(sb7.toString());
                if (z3) {
                    EnumC2348Wo2 enumC2348Wo114 = EnumC2348Wo2.EYES;
                    String str611113 = ((BR0) dr0).a;
                    c5766lQ4.O = str611113;
                    strH = AbstractC1329Mu.h("They sent a picture with this message. A model that can see looked at it and described it as: ", str611113);
                    enumC2348Wo8 = enumC2348Wo114;
                } else {
                    enumC2348Wo8 = enumC2348Wo9;
                }
                str16 = str27;
                str15 = str29;
                str6 = str28;
                c4084f12 = c4084f14;
                s73 = s719;
                enumC2348Wo12 = enumC2348Wo8;
                if (enumC2348Wo8 == enumC2348Wo7) {
                    enumC2348Wo5 = enumC2348Wo7;
                    list2 = list;
                    c5608kp4 = c5608kp3;
                    j4 = j3;
                    str25 = str16;
                    enumC2348Wo6 = enumC2348Wo12;
                    str22 = null;
                    ST2 st110 = st6;
                    c4084f11 = c4084f12;
                    st5 = st110;
                    C3816e8 c3816e1112 = c3816e13;
                    xu2 = xu4;
                    str20 = str6;
                    str24 = str5;
                    s74 = s73;
                    c5766lQ3 = c5766lQ4;
                    str23 = str15;
                    str19 = str14;
                    str21 = strH;
                    c3816e12 = c3816e1112;
                } else {
                    enumC2348Wo5 = enumC2348Wo7;
                    list2 = list;
                    c5608kp4 = c5608kp3;
                    j4 = j3;
                    str25 = str16;
                    enumC2348Wo6 = enumC2348Wo12;
                    str22 = null;
                    ST2 st111 = st6;
                    c4084f11 = c4084f12;
                    st5 = st111;
                    C3816e8 c3816e1113 = c3816e13;
                    xu2 = xu4;
                    str20 = str6;
                    str24 = str5;
                    s74 = s73;
                    c5766lQ3 = c5766lQ4;
                    str23 = str15;
                    str19 = str14;
                    str21 = strH;
                    c3816e12 = c3816e1113;
                }
                sb = new StringBuilder();
                enumC2348Wo10 = enumC2348Wo6;
                sb.append(st5.b);
                arrayList3 = new ArrayList();
                while (r31.hasNext()) {
                    S72 s7110 = s74;
                    String str611114 = str23;
                    String str611115 = str24;
                    if (((C0874Ik) obj6).a == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        arrayList3.add(obj6);
                    }
                    str24 = str611115;
                    s74 = s7110;
                    str23 = str611114;
                }
                str31 = str23;
                s75 = s74;
                str32 = str24;
                while (r7.hasNext()) {
                    sb.append('\n');
                    sb.append(c0874Ik.b);
                }
                if (((CharSequence) c5766lQ3.O).length() > 0) {
                    sb.append('\n');
                    sb.append((String) c5766lQ3.O);
                }
                string3 = sb.toString();
                strG = NK.g(c3816e12.a("supportSystem", new C5911ly1("owner", str25), new C5911ly1("assistant", str19)), "\n\n", c3816e12.b("supportKb"));
                jElapsedRealtime3 = 75000 - (SystemClock.elapsedRealtime() - j4);
                if (jElapsedRealtime3 >= 10000) {
                    String strD11 = d(c3816e12, st5, list2, str25, str19, str21);
                    c5073ip2.R = st5;
                    c5073ip2.S = c3816e12;
                    c5073ip2.T = str20;
                    c5073ip2.U = str32;
                    c5073ip2.V = str31;
                    st7 = st5;
                    c5073ip2.W = s75;
                    c5073ip2.X = str25;
                    c5073ip2.Y = str19;
                    c5073ip2.Z = list2;
                    c5073ip2.a0 = enumC2348Wo10;
                    c5073ip2.b0 = str21;
                    str41 = str22;
                    c5073ip2.c0 = str41;
                    c5073ip2.d0 = string3;
                    c5073ip2.e0 = strG;
                    list5 = list2;
                    c5073ip2.f0 = enumC2433Xk;
                    c5073ip2.g0 = j4;
                    c5073ip2.k0 = 5;
                    str36 = str32;
                    str42 = str21;
                    str43 = str2;
                    j5 = j4;
                    str33 = str;
                    str44 = str20;
                    enumC2348Wo11 = enumC2348Wo5;
                    str40 = strG;
                    objB = c5608kp4.b(c4084f11, strG, strD11, str41, jElapsedRealtime3, c5073ip2);
                    xu5 = xu2;
                    if (objB == xu5) {
                        return xu5;
                    }
                    str45 = str41;
                    str46 = str19;
                    str35 = string3;
                    str47 = str44;
                    enumC2433Xk3 = enumC2433Xk;
                    str38 = str42;
                    str48 = str31;
                    s76 = s75;
                    list4 = list5;
                    c8532vk = (AbstractC9604zk) objB;
                    if (c8532vk instanceof C9336yk) {
                        c9336yk = (C9336yk) c8532vk;
                    } else {
                        c9336yk = null;
                    }
                    if (c9336yk != null) {
                        str58 = c9336yk.a;
                    } else {
                        str58 = null;
                    }
                    if (str45 != null) {
                        c8532vk = new C8532vk("vision_echo");
                    }
                    o63E = e(str35, str48, str47, str46, c8532vk);
                    if (o63E instanceof C1412No2) {
                        C1412No2 c1412No12 = (C1412No2) o63E;
                        return new C3200bp2(new C2660Zo2(c1412No12.c, c1412No12.d, c1412No12.e, c1412No12.f, enumC2433Xk, enumC2348Wo10, str47), SystemClock.elapsedRealtime() - j5);
                    }
                    if (o63E instanceof C1516Oo2) {
                        return new C3200bp2(new C2932ap2(str33, ((C1516Oo2) o63E).c), SystemClock.elapsedRealtime() - j5);
                    }
                    if (o63E instanceof C1308Mo2) {
                        C1308Mo2 c1308Mo7 = (C1308Mo2) o63E;
                        if (c8532vk instanceof C8532vk) {
                            c8532vk2 = (C8532vk) c8532vk;
                        } else {
                            c8532vk2 = null;
                        }
                        if (c8532vk2 != null) {
                            strE = null;
                        } else {
                            strE = null;
                        }
                        if (strE == null) {
                            strE = str60;
                        }
                        File file12 = AbstractC3806e6.a;
                        EnumC0893Io2 enumC0893Io9 = c1308Mo7.c;
                        String str611116 = str47;
                        AbstractC3806e6.c("SUPPORT agentic gave no reply why=" + enumC0893Io9.O + strE + str43 + (SystemClock.elapsedRealtime() - j5) + " - trying the helper");
                        str34 = str46;
                        str39 = str48;
                        str37 = str611116;
                        enumC0893Io2 = enumC0893Io9;
                    } else {
                        String str611117 = str47;
                        str34 = str46;
                        str39 = str48;
                        str37 = str611117;
                        enumC0893Io2 = null;
                    }
                    enumC2433Xk2 = enumC2433Xk3;
                } else {
                    str33 = str;
                    enumC2348Wo11 = enumC2348Wo5;
                    xu5 = xu2;
                    String str711 = str20;
                    enumC2348Wo18 = enumC2348Wo18;
                    list4 = list2;
                    str34 = str19;
                    c3816e12 = c3816e12;
                    str25 = str25;
                    str35 = string3;
                    str36 = str32;
                    st7 = st5;
                    str37 = str711;
                    str38 = str21;
                    j5 = j4;
                    str39 = str31;
                    s76 = s75;
                    enumC2348Wo10 = enumC2348Wo10;
                    str40 = strG;
                    enumC2433Xk2 = null;
                    enumC0893Io2 = null;
                }
                if (90000 - (SystemClock.elapsedRealtime() - j5) < 15000) {
                    if (enumC0893Io2 == null) {
                        enumC0893Io2 = EnumC0893Io2.TIMEOUT;
                    }
                    return new C3200bp2(new C2452Xo2(enumC0893Io2, str36, str37, enumC2433Xk2), SystemClock.elapsedRealtime() - j5);
                }
                if (enumC2348Wo10 == enumC2348Wo18) {
                    enumC2348Wo13 = enumC2348Wo11;
                } else {
                    enumC2348Wo13 = enumC2348Wo10;
                }
                if (enumC2348Wo10 == enumC2348Wo18) {
                    str38 = "They sent a picture with this message, but it could not be looked at. Do not guess what it shows.";
                }
                String strD12 = d(c3816e12, st7, list4, str25, str34, str38);
                C5321jl c5321jl10 = C5321jl.a;
                long jElapsedRealtime15 = 90000 - (SystemClock.elapsedRealtime() - j5);
                c5073ip2.R = str37;
                c5073ip2.S = str36;
                c5073ip2.T = str39;
                c5073ip2.U = str34;
                c5073ip2.V = str35;
                c5073ip2.W = enumC2433Xk2;
                c5073ip2.X = enumC0893Io2;
                c5073ip2.Y = enumC2348Wo13;
                enumC2348Wo14 = enumC2348Wo13;
                c5073ip2.Z = null;
                c5073ip2.a0 = null;
                c5073ip2.b0 = null;
                c5073ip2.c0 = null;
                c5073ip2.d0 = null;
                c5073ip2.e0 = null;
                c5073ip2.f0 = null;
                c5073ip2.g0 = j5;
                c5073ip2.k0 = 6;
                str50 = str36;
                str51 = str39;
                str52 = str34;
                enumC2433Xk4 = enumC2433Xk2;
                objC = c5321jl10.c(s76, str40, strD12, jElapsedRealtime15, c5073ip2);
                if (objC == xu5) {
                    return xu5;
                }
                str53 = str50;
                enumC2433Xk5 = enumC2433Xk4;
                obj4 = objC;
                str54 = str35;
                enumC0893Io3 = enumC0893Io2;
                enumC2348Wo15 = enumC2348Wo14;
                str55 = str52;
                str56 = str51;
                str57 = str37;
                j6 = j5;
                abstractC9604zk = (AbstractC9604zk) obj4;
                o63E2 = e(str54, str56, str57, str55, abstractC9604zk);
                z4 = o63E2 instanceof C1412No2;
                enumC2433Xk6 = EnumC2433Xk.HELPER;
                if (z4) {
                    C1412No2 c1412No13 = (C1412No2) o63E2;
                    return new C3200bp2(new C2660Zo2(c1412No13.c, c1412No13.d, c1412No13.e, c1412No13.f, enumC2433Xk6, enumC2348Wo15, str57), SystemClock.elapsedRealtime() - j6);
                }
                if (o63E2 instanceof C1516Oo2) {
                    return new C3200bp2(new C2932ap2(str33, ((C1516Oo2) o63E2).c), SystemClock.elapsedRealtime() - j6);
                }
                if (o63E2 instanceof C1308Mo2) {
                    throw new C6288nN();
                }
                z5 = abstractC9604zk instanceof C8800wk;
                if (!z5) {
                    enumC0893Io3 = null;
                }
                if (enumC0893Io3 == null) {
                    enumC0893Io3 = ((C1308Mo2) o63E2).c;
                }
                if (!z5) {
                    enumC2433Xk5 = enumC2433Xk6;
                }
                return new C3200bp2(new C2452Xo2(enumC0893Io3, str53, str57, enumC2433Xk5), SystemClock.elapsedRealtime() - j6);
            case 5:
                long j10 = c5073ip2.g0;
                EnumC2433Xk enumC2433Xk8 = (EnumC2433Xk) c5073ip2.f0;
                String str84 = (String) c5073ip2.e0;
                str35 = c5073ip2.d0;
                String str85 = (String) c5073ip2.c0;
                str38 = (String) c5073ip2.b0;
                EnumC2348Wo2 enumC2348Wo21 = (EnumC2348Wo2) c5073ip2.a0;
                list4 = (List) c5073ip2.Z;
                String str86 = (String) c5073ip2.Y;
                String str87 = (String) c5073ip2.X;
                s76 = (S72) c5073ip2.W;
                String str88 = c5073ip2.V;
                String str89 = (String) c5073ip2.U;
                String str90 = (String) c5073ip2.T;
                C3816e8 c3816e22 = (C3816e8) c5073ip2.S;
                ST2 st20 = (ST2) c5073ip2.R;
                Gg3.i(obj4);
                enumC2348Wo10 = enumC2348Wo21;
                str60 = "";
                str40 = str84;
                str43 = " ms=";
                enumC2348Wo11 = enumC2348Wo17;
                str45 = str85;
                xu5 = xu6;
                str48 = str88;
                c3816e12 = c3816e22;
                enumC2433Xk = enumC2433Xk7;
                str25 = str87;
                st7 = st20;
                str46 = str86;
                str36 = str89;
                enumC2433Xk3 = enumC2433Xk8;
                objB = obj4;
                str33 = "personal";
                str47 = str90;
                j5 = j10;
                c8532vk = (AbstractC9604zk) objB;
                if (c8532vk instanceof C9336yk) {
                    c9336yk = (C9336yk) c8532vk;
                } else {
                    c9336yk = null;
                }
                if (c9336yk != null) {
                    str58 = c9336yk.a;
                } else {
                    str58 = null;
                }
                if (str45 != null) {
                    c8532vk = new C8532vk("vision_echo");
                }
                o63E = e(str35, str48, str47, str46, c8532vk);
                if (o63E instanceof C1412No2) {
                    C1412No2 c1412No14 = (C1412No2) o63E;
                    return new C3200bp2(new C2660Zo2(c1412No14.c, c1412No14.d, c1412No14.e, c1412No14.f, enumC2433Xk, enumC2348Wo10, str47), SystemClock.elapsedRealtime() - j5);
                }
                if (o63E instanceof C1516Oo2) {
                    return new C3200bp2(new C2932ap2(str33, ((C1516Oo2) o63E).c), SystemClock.elapsedRealtime() - j5);
                }
                if (o63E instanceof C1308Mo2) {
                    C1308Mo2 c1308Mo8 = (C1308Mo2) o63E;
                    if (c8532vk instanceof C8532vk) {
                        c8532vk2 = (C8532vk) c8532vk;
                    } else {
                        c8532vk2 = null;
                    }
                    if (c8532vk2 != null) {
                        strE = null;
                    } else {
                        strE = null;
                    }
                    if (strE == null) {
                        strE = str60;
                    }
                    File file13 = AbstractC3806e6.a;
                    EnumC0893Io2 enumC0893Io10 = c1308Mo8.c;
                    String str611118 = str47;
                    AbstractC3806e6.c("SUPPORT agentic gave no reply why=" + enumC0893Io10.O + strE + str43 + (SystemClock.elapsedRealtime() - j5) + " - trying the helper");
                    str34 = str46;
                    str39 = str48;
                    str37 = str611118;
                    enumC0893Io2 = enumC0893Io10;
                } else {
                    String str611119 = str47;
                    str34 = str46;
                    str39 = str48;
                    str37 = str611119;
                    enumC0893Io2 = null;
                }
                enumC2433Xk2 = enumC2433Xk3;
                if (90000 - (SystemClock.elapsedRealtime() - j5) < 15000) {
                    if (enumC0893Io2 == null) {
                        enumC0893Io2 = EnumC0893Io2.TIMEOUT;
                    }
                    return new C3200bp2(new C2452Xo2(enumC0893Io2, str36, str37, enumC2433Xk2), SystemClock.elapsedRealtime() - j5);
                }
                if (enumC2348Wo10 == enumC2348Wo18) {
                    enumC2348Wo13 = enumC2348Wo11;
                } else {
                    enumC2348Wo13 = enumC2348Wo10;
                }
                if (enumC2348Wo10 == enumC2348Wo18) {
                    str38 = "They sent a picture with this message, but it could not be looked at. Do not guess what it shows.";
                }
                String strD13 = d(c3816e12, st7, list4, str25, str34, str38);
                C5321jl c5321jl11 = C5321jl.a;
                long jElapsedRealtime16 = 90000 - (SystemClock.elapsedRealtime() - j5);
                c5073ip2.R = str37;
                c5073ip2.S = str36;
                c5073ip2.T = str39;
                c5073ip2.U = str34;
                c5073ip2.V = str35;
                c5073ip2.W = enumC2433Xk2;
                c5073ip2.X = enumC0893Io2;
                c5073ip2.Y = enumC2348Wo13;
                enumC2348Wo14 = enumC2348Wo13;
                c5073ip2.Z = null;
                c5073ip2.a0 = null;
                c5073ip2.b0 = null;
                c5073ip2.c0 = null;
                c5073ip2.d0 = null;
                c5073ip2.e0 = null;
                c5073ip2.f0 = null;
                c5073ip2.g0 = j5;
                c5073ip2.k0 = 6;
                str50 = str36;
                str51 = str39;
                str52 = str34;
                enumC2433Xk4 = enumC2433Xk2;
                objC = c5321jl11.c(s76, str40, strD13, jElapsedRealtime16, c5073ip2);
                if (objC == xu5) {
                    return xu5;
                }
                str53 = str50;
                enumC2433Xk5 = enumC2433Xk4;
                obj4 = objC;
                str54 = str35;
                enumC0893Io3 = enumC0893Io2;
                enumC2348Wo15 = enumC2348Wo14;
                str55 = str52;
                str56 = str51;
                str57 = str37;
                j6 = j5;
                abstractC9604zk = (AbstractC9604zk) obj4;
                o63E2 = e(str54, str56, str57, str55, abstractC9604zk);
                z4 = o63E2 instanceof C1412No2;
                enumC2433Xk6 = EnumC2433Xk.HELPER;
                if (z4) {
                    C1412No2 c1412No15 = (C1412No2) o63E2;
                    return new C3200bp2(new C2660Zo2(c1412No15.c, c1412No15.d, c1412No15.e, c1412No15.f, enumC2433Xk6, enumC2348Wo15, str57), SystemClock.elapsedRealtime() - j6);
                }
                if (o63E2 instanceof C1516Oo2) {
                    return new C3200bp2(new C2932ap2(str33, ((C1516Oo2) o63E2).c), SystemClock.elapsedRealtime() - j6);
                }
                if (o63E2 instanceof C1308Mo2) {
                    throw new C6288nN();
                }
                z5 = abstractC9604zk instanceof C8800wk;
                if (!z5) {
                    enumC0893Io3 = null;
                }
                if (enumC0893Io3 == null) {
                    enumC0893Io3 = ((C1308Mo2) o63E2).c;
                }
                if (!z5) {
                    enumC2433Xk5 = enumC2433Xk6;
                }
                return new C3200bp2(new C2452Xo2(enumC0893Io3, str53, str57, enumC2433Xk5), SystemClock.elapsedRealtime() - j6);
            case 6:
                j6 = c5073ip2.g0;
                EnumC2348Wo2 enumC2348Wo22 = (EnumC2348Wo2) c5073ip2.Y;
                EnumC0893Io2 enumC0893Io11 = (EnumC0893Io2) c5073ip2.X;
                enumC2433Xk5 = (EnumC2433Xk) c5073ip2.W;
                str54 = c5073ip2.V;
                str55 = (String) c5073ip2.U;
                str56 = (String) c5073ip2.T;
                str53 = (String) c5073ip2.S;
                str57 = (String) c5073ip2.R;
                Gg3.i(obj4);
                enumC2348Wo15 = enumC2348Wo22;
                enumC0893Io3 = enumC0893Io11;
                str33 = "personal";
                abstractC9604zk = (AbstractC9604zk) obj4;
                o63E2 = e(str54, str56, str57, str55, abstractC9604zk);
                z4 = o63E2 instanceof C1412No2;
                enumC2433Xk6 = EnumC2433Xk.HELPER;
                if (z4) {
                    C1412No2 c1412No16 = (C1412No2) o63E2;
                    return new C3200bp2(new C2660Zo2(c1412No16.c, c1412No16.d, c1412No16.e, c1412No16.f, enumC2433Xk6, enumC2348Wo15, str57), SystemClock.elapsedRealtime() - j6);
                }
                if (o63E2 instanceof C1516Oo2) {
                    return new C3200bp2(new C2932ap2(str33, ((C1516Oo2) o63E2).c), SystemClock.elapsedRealtime() - j6);
                }
                if (o63E2 instanceof C1308Mo2) {
                    throw new C6288nN();
                }
                z5 = abstractC9604zk instanceof C8800wk;
                if (!z5) {
                    enumC0893Io3 = null;
                }
                if (enumC0893Io3 == null) {
                    enumC0893Io3 = ((C1308Mo2) o63E2).c;
                }
                if (!z5) {
                    enumC2433Xk5 = enumC2433Xk6;
                }
                return new C3200bp2(new C2452Xo2(enumC0893Io3, str53, str57, enumC2433Xk5), SystemClock.elapsedRealtime() - j6);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
