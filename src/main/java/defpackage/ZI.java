package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class ZI {
    public final WU a;
    public final C2240Vn2 b;
    public final C4410gM c;
    public final S12 d;
    public final InterfaceC0555Fi0 e;
    public final InterfaceC0555Fi0 f;
    public final InterfaceC0035Ai0 g;
    public final LJ h;
    public final InterfaceC0659Gi0 i;
    public volatile C2020Tk2 j;
    public final C3208br2 k = new C3208br2(new C8864x(this, 14));
    public volatile String l = "";

    public ZI(WU wu, C2240Vn2 c2240Vn2, C4410gM c4410gM, S12 s12, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0555Fi0 interfaceC0555Fi1, E0 e0, LJ lj, InterfaceC0659Gi0 interfaceC0659Gi0) {
        this.a = wu;
        this.b = c2240Vn2;
        this.c = c4410gM;
        this.d = s12;
        this.e = interfaceC0555Fi0;
        this.f = interfaceC0555Fi1;
        this.g = e0;
        this.h = lj;
        this.i = interfaceC0659Gi0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [Q50] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList] */
    public static YJ a(YJ yj, List list, String str) {
        ?? arrayList;
        List list2;
        if (yj == null || (list2 = yj.b) == null) {
            arrayList = 0;
        } else {
            arrayList = new ArrayList();
            for (Object obj : list2) {
                if (((PE1) obj).d == NE1.Q) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList == 0) {
            arrayList = Q50.O;
        }
        List list3 = YJ.e;
        List list4 = C8770wd3.M(str, list).b;
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(list4, 10));
        int i = 0;
        for (Object obj2 : list4) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            arrayList2.add(PE1.a((PE1) obj2, arrayList.size() + i + 1, null, null, 62));
            i = i2;
        }
        return new YJ((yj != null ? yj.d : 0) + 1, yj != null ? yj.c : System.currentTimeMillis(), AbstractC5868ln2.s0(str).toString(), AbstractC6552oM.l0(AbstractC6552oM.c0(arrayList2, arrayList), 20));
    }

    public static String f(LinkedHashSet linkedHashSet) {
        return linkedHashSet.isEmpty() ? "Kaam ho gaya." : "Ho gaya. Files: ".concat(AbstractC6552oM.Q(linkedHashSet, ", ", null, null, null, 62));
    }

    public static void j(MK mk, YJ yj) {
        synchronized (QK.a) {
            QK.k = yj;
        }
        mk.e(yj);
    }

    public static String k(String str, String str2) {
        return AbstractC5868ln2.q0(ModuleDescriptor.MODULE_VERSION, str + "\n" + str2);
    }

    public final UL b(C3064bK c3064bK, QL ql) {
        C4410gM c4410gM;
        boolean z;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ql.k.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            c4410gM = this.c;
            if (!zHasNext) {
                break;
            }
            PL pl = (PL) it.next();
            Set set = XJ.a;
            String strF = XJ.f(pl.a);
            if (strF == null) {
                arrayList2.add(pl.a + ": path allowed nahi hai");
            } else if (c4410gM.u(c3064bK.a, strF, pl.b)) {
                arrayList.add(strF);
            } else {
                arrayList2.add(strF.concat(": save nahi hui (bahut badi, ya path issue)"));
            }
        }
        List list = ql.a;
        if (!list.isEmpty()) {
            String str = c3064bK.a;
            c4410gM.getClass();
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                A5 a5 = (A5) it2.next();
                Set set2 = XJ.a;
                String strF2 = XJ.f(a5.a);
                if (strF2 == null) {
                    arrayList5.add(a5.a + ": ye path allowed nahi hai (project ke andar simple relative path do)");
                } else {
                    String str2 = a5.b;
                    int length = str2.length();
                    String str3 = a5.c;
                    if (length != 0) {
                        String strQ = c4410gM.q(str, strF2);
                        if (strQ != null) {
                            File file = AbstractC3806e6.a;
                            AbstractC3806e6.c("  CODE repaired ".concat(strQ));
                            arrayList6.add(strQ);
                        }
                        InterfaceC3874eM interfaceC3874eMM = c4410gM.m(str, strF2);
                        if (interfaceC3874eMM instanceof C3072bM) {
                            S53 s53F = Ki3.f(((C3072bM) interfaceC3874eMM).a, str2, str3, false);
                            if (s53F instanceof A40) {
                                String str4 = ((A40) s53F).c;
                                if (c4410gM.u(str, strF2, str4)) {
                                    arrayList4.add(strF2);
                                } else {
                                    arrayList5.add(c4410gM.o(str, strF2, str4));
                                }
                            } else if (s53F instanceof C9422z40) {
                                StringBuilder sbI = AbstractC6079mb1.i(strF2, ": ye snippet file me ");
                                sbI.append(((C9422z40) s53F).c);
                                sbI.append(" baar hai - aur upar-neeche ki lines bhi quote karo");
                                arrayList5.add(sbI.toString());
                            } else if (s53F.equals(B40.c)) {
                                arrayList5.add(strF2 + ": quote kiya hua snippet file me mila hi nahi - pehle READ " + strF2 + " karo");
                            } else if (s53F.equals(C40.c)) {
                                arrayList5.add(strF2.concat(": purana aur naya text same hai"));
                            }
                        } else if (interfaceC3874eMM.equals(ZL.a)) {
                            arrayList5.add(strF2.concat(": file exist hi nahi karti - naye file ke liye SEARCH section me (new file) likho"));
                        } else if (interfaceC3874eMM instanceof C3339cM) {
                            StringBuilder sbI2 = AbstractC6079mb1.i(strF2, ": file bahut badi hai (");
                            sbI2.append(((C3339cM) interfaceC3874eMM).a);
                            sbI2.append(" characters) - itni badi file edit nahi ho sakti, chhoti files me todo");
                            arrayList5.add(sbI2.toString());
                        } else if (interfaceC3874eMM.equals(C2804aM.a)) {
                            arrayList5.add(strF2.concat(": ye text/code file nahi hai - ise edit nahi kiya ja sakta"));
                        } else {
                            if (!(interfaceC3874eMM instanceof C3607dM)) {
                                throw new C6288nN();
                            }
                            StringBuilder sbI3 = AbstractC6079mb1.i(strF2, ": padhi nahi ja saki (");
                            sbI3.append(((C3607dM) interfaceC3874eMM).a);
                            sbI3.append(")");
                            arrayList5.add(sbI3.toString());
                        }
                        it2 = it2;
                    } else if (c4410gM.u(str, strF2, str3)) {
                        arrayList4.add(strF2);
                    } else {
                        arrayList5.add(c4410gM.o(str, strF2, str3));
                    }
                }
            }
            z = false;
            arrayList.addAll(arrayList4);
            arrayList2.addAll(arrayList5);
            arrayList3.addAll(arrayList6);
        } else {
            z = false;
        }
        for (String str5 : ql.d) {
            String str6 = c3064bK.a;
            c4410gM.getClass();
            String strF3 = XJ.f(str5);
            if (strF3 == null ? z : new File(c4410gM.d(str6), strF3).delete()) {
                C8951xJ.a.k("delete ".concat(str5));
            }
        }
        return new UL(AbstractC6552oM.C(arrayList), arrayList2, AbstractC6552oM.C(arrayList3));
    }

    public final AW2 c(C3064bK c3064bK, YJ yj, PE1 pe1, String str, String str2, String str3, RJ rj) {
        boolean z = false;
        String strC = C3302cC2.c("codeAgentSystem", new C5911ly1[0]);
        if (strC == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(strC);
        String str4 = (String) this.g.a();
        if (str4 != null) {
            if (!(!AbstractC8011tn2.o(str4))) {
                str4 = null;
            }
            if (str4 != null) {
                C3302cC2 c3302cC2 = C3302cC2.a;
                String strC2 = C3302cC2.c("codeAgentPlaybook", new C5911ly1("playbook", AbstractC5868ln2.p0(8000, str4)));
                if (strC2 == null) {
                    strC2 = "";
                }
                sb.append(strC2);
            }
        }
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        LJ lj = this.h;
        if (lj != null) {
            String strA = lj.b().a();
            String str5 = AbstractC8011tn2.o(strA) ^ true ? strA : null;
            if (str5 != null) {
                sb2.append(str5);
                sb2.append('\n');
            }
        }
        sb2.append("PROJECT: ");
        sb2.append(c3064bK.b);
        String str6 = c3064bK.c;
        if (!AbstractC8011tn2.o(str6)) {
            sb2.append(" — ");
            sb2.append(AbstractC5868ln2.p0(200, str6));
        }
        sb2.append("\nFILES ABHI: ");
        String strQ = AbstractC6552oM.Q(C4410gM.h(this.c, c3064bK.a), ", ", null, null, null, 62);
        if (strQ.length() == 0) {
            strQ = "(khaali — naya project)";
        }
        sb2.append(strQ);
        if (!AbstractC8011tn2.o(str2)) {
            C3302cC2 c3302cC3 = C3302cC2.a;
            String strC3 = C3302cC2.c("codeAgentSource", new C5911ly1("source", str2));
            if (strC3 == null) {
                strC3 = "";
            }
            sb2.append(strC3);
        }
        if (yj == null) {
            C3302cC2 c3302cC4 = C3302cC2.a;
            String strC4 = C3302cC2.c("codeAgentNoPlan", new C5911ly1("request", str));
            if (strC4 == null) {
                strC4 = "";
            }
            sb2.append(strC4);
        } else {
            sb2.append("\n\nPLAN:\n");
            sb2.append(yj.h());
            if (pe1 != null) {
                sb2.append("\n\nABHI YE STEP: ");
                sb2.append(pe1.a);
                sb2.append(". ");
                sb2.append(pe1.b);
            }
            sb2.append("\n\nMOOL KAAM: ");
            sb2.append(str);
        }
        if (!AbstractC8011tn2.o(str3)) {
            sb2.append("\n\nAB TAK:\n");
            sb2.append(AbstractC5868ln2.q0(ModuleDescriptor.MODULE_VERSION, str3));
        }
        if (rj != null) {
            C3302cC2 c3302cC5 = C3302cC2.a;
            C5911ly1 c5911ly1 = new C5911ly1("path", rj.a);
            C5911ly1 c5911ly2 = new C5911ly1("parts", String.valueOf(rj.c));
            String str7 = rj.b;
            C5911ly1 c5911ly3 = new C5911ly1("lines", String.valueOf(AbstractC5868ln2.e0(AbstractC5868ln2.Z(str7, "\n"), new String[]{"\n"}).size()));
            List listE0 = AbstractC5868ln2.e0(AbstractC5868ln2.Z(str7, "\n"), new String[]{"\n"});
            int size = listE0.size() - 40;
            if (size < 0) {
                size = 0;
            }
            String strC5 = C3302cC2.c("codeAgentPending", c5911ly1, c5911ly2, c5911ly3, new C5911ly1("tail", AbstractC6552oM.Q(listE0.subList(size, listE0.size()), "\n", null, null, null, 62)));
            sb2.append(strC5 != null ? strC5 : "");
        } else {
            C3302cC2 c3302cC6 = C3302cC2.a;
            String strC6 = C3302cC2.c("codeAgentNextStep", new C5911ly1[0]);
            sb2.append(strC6 != null ? strC6 : "");
        }
        return new AW2(string, sb2.toString(), z, 5);
    }

    public final synchronized void d() {
        QK qk = QK.a;
        String str = QK.c;
        if (!(!AbstractC8011tn2.o(str))) {
            str = null;
        }
        if (str != null) {
            C4410gM c4410gM = this.c;
            c4410gM.getClass();
            MK mk = new MK(new File(c4410gM.j(str), "session.json"));
            synchronized (mk.b) {
                mk.h(LK.a(mk.d(), null, null, null, null, 0, null, null, "user", 127));
            }
        }
        C8951xJ.a.j("Ruk gayi — jo bana tha wo safe hai.");
        C2020Tk2 c2020Tk2 = this.j;
        if (c2020Tk2 != null) {
            c2020Tk2.g(null);
        }
        this.j = null;
        synchronized (QK.a) {
            try {
                if (QK.b.equals("running")) {
                    QK.b = "cancelled";
                }
                QK.e = "";
                QK.f = "";
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0096 -> B:26:0x0099). Please report as a decompilation issue!!! */
    public final Object e(long j, InterfaceC4174fU interfaceC4174fU) {
        RI ri;
        ZI zi;
        ZI zi2;
        long j2;
        long j3;
        if (interfaceC4174fU instanceof RI) {
            ri = (RI) interfaceC4174fU;
            int i = ri.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                ri.W = i - Integer.MIN_VALUE;
                zi = this;
            } else {
                zi = this;
                ri = new RI(zi, interfaceC4174fU);
            }
        } else {
            zi = this;
            ri = new RI(zi, interfaceC4174fU);
        }
        Object obj = ri.U;
        XU xu = XU.O;
        int i2 = ri.W;
        if (i2 == 0) {
            Gg3.i(obj);
            long j4 = AbstractC9316yf3.j(j / ((long) 1000), 1L, 900L);
            C8951xJ.a.h(EnumC8415vJ.V, AbstractC2951au1.f(j4, "Rate limit — ", "s ruk kar phir koshish karungi (free tier)."));
            File file = AbstractC3806e6.a;
            AbstractC0094Ax.t(j4, "  CODE: rate-limited, waiting ", "s then retrying the turn");
            zi2 = zi;
            j2 = j4;
            if (j2 > 0 || !AbstractC8746wY2.j(zi2.a)) {
                return UG2.a;
            }
            QK qk = QK.a;
            QK.e = AbstractC2951au1.f(j2, "Rate limit — ", "s baad phir");
            j3 = j2 > 10 ? 5L : 1L;
            ri.R = zi2;
            ri.S = j2;
            ri.T = j3;
            ri.W = 1;
            if (R03.b(((long) 1000) * j3, ri) == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j3 = ri.T;
            j2 = ri.S;
            zi2 = ri.R;
            Gg3.i(obj);
        }
        j2 -= j3;
        if (j2 > 0) {
        }
        return UG2.a;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00de  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object g(C3064bK c3064bK, MK mk, YJ yj, InterfaceC4174fU interfaceC4174fU) {
        SI si;
        Integer numValueOf;
        Object objPrevious;
        String string;
        String string2;
        if (interfaceC4174fU instanceof SI) {
            si = (SI) interfaceC4174fU;
            int i = si.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                si.V = i - Integer.MIN_VALUE;
            } else {
                si = new SI(this, interfaceC4174fU);
            }
        } else {
            si = new SI(this, interfaceC4174fU);
        }
        Object objB = si.T;
        XU xu = XU.O;
        int i2 = si.V;
        if (i2 == 0) {
            Gg3.i(objB);
            QK qk = QK.a;
            QK.g = true;
            QK.e = "Ban gaya — dekh rahi hoon kaisa laga";
            C8951xJ.a.j("Build finished — dekh rahi hoon asli page.");
            SL sl = (SL) this.k.getValue();
            C3064bK c3064bKI = this.c.i(c3064bK.a);
            if (c3064bKI != null) {
                c3064bK = c3064bKI;
            }
            si.R = mk;
            si.S = yj;
            si.V = 1;
            objB = sl.b(c3064bK, "Ye page BAN CHUKA hai aur user ko dene wali hoon. Batao ye dene layak hai ya\nnahi.\n\nSirf ASLI kharabi dekho - wo cheezein jo koi bhi dekh kar kahega \"ye toota\nhua hai\":\n- koi cheez doosri ke UPAR chadhi hui (menu heading par, text image par)\n- screen se BAHAR nikla content, ya side me scroll karna pad raha ho\n- khaali/safed page, ya aadha rendered section\n- text jo padha na ja sake (background me kho gaya, ya bahut chhota)\n- ek hi page par do-do accent colour ya do-do tarah ke card\n- button/link jo dikh hi nahi rahe ya ek doosre se chipke hain\n- links jo bina jagah ke ek line me sat gaye hain\n\nChhoti pasand-napasand (thoda zyada spacing hota, ye shade behtar lagta) ko\nkharabi NA maano - wo theek hai.\n\nSABSE AAKHRI line me se ek exactly aise likho:\nVERDICT: THEEK\nVERDICT: TOOTA - <kya toota hai, ek line me, jagah ke saath>", si);
            if (objB == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            yj = si.S;
            mk = si.R;
            Gg3.i(objB);
        }
        String str = (String) objB;
        mk.b("action", "final look: ".concat(AbstractC5868ln2.p0(300, str)));
        List listS = AbstractC5868ln2.S(str);
        ListIterator listIterator = listS.listIterator(listS.size());
        do {
            numValueOf = null;
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!AbstractC5868ln2.x((String) objPrevious, "VERDICT:", true));
        String str2 = (String) objPrevious;
        if (str2 == null || (string2 = AbstractC5868ln2.s0(str2).toString()) == null) {
            string = null;
        } else {
            String string3 = AbstractC5868ln2.s0(AbstractC5868ln2.x0(AbstractC5868ln2.s0(string2.substring(AbstractC5868ln2.K(string2, ':', AbstractC5868ln2.I(0, string2, "VERDICT:", true), false, 4) + 1)).toString(), '-', 8212, ' ')).toString();
            if (string3.length() == 0 || AbstractC8011tn2.u(string3, "THEEK", true)) {
                string = null;
            } else {
                string = AbstractC5868ln2.s0(AbstractC5868ln2.x0(AbstractC5868ln2.X("toota", AbstractC5868ln2.X("TOOTA", string3)), '-', 8212, ':', ' ')).toString();
                if (string.length() <= 0) {
                    string = null;
                }
            }
        }
        if (string == null) {
            C8951xJ.a.i("Dekh liya — kuch toota hua nahi dikha.");
            return null;
        }
        C8951xJ.a.f("Page par dikkat: ".concat(AbstractC5868ln2.p0(70, string)));
        C3302cC2 c3302cC2 = C3302cC2.a;
        String strC = C3302cC2.c("codeAgentFinalFix", new C5911ly1("broken", string));
        if (strC == null) {
            return null;
        }
        List list = YJ.e;
        Q50 q50 = Q50.O;
        yj.getClass();
        String string4 = AbstractC5868ln2.s0(strC).toString();
        if (string4.length() == 0) {
            return yj;
        }
        List list2 = yj.b;
        if (list2.size() >= 20) {
            return yj;
        }
        Iterator it = list2.iterator();
        if (it.hasNext()) {
            numValueOf = Integer.valueOf(((PE1) it.next()).a);
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((PE1) it.next()).a);
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
        }
        return YJ.b(yj, AbstractC6552oM.d0(new PE1((numValueOf != null ? numValueOf.intValue() : 0) + 1, string4, q50, 5), list2));
    }

    public final boolean h() {
        C2020Tk2 c2020Tk2 = this.j;
        return c2020Tk2 != null && c2020Tk2.c();
    }

    public final void i(C3064bK c3064bK, MK mk, YJ yj, String str, Set set, int i, QI qi) throws JSONException {
        String str2;
        String str3;
        C3064bK c3064bKI = this.c.i(c3064bK.a);
        C3064bK c3064bK2 = c3064bKI == null ? c3064bK : c3064bKI;
        List listH = C4410gM.h(this.c, c3064bK.a);
        String strE = XJ.e(listH);
        if (strE == null) {
            strE = c3064bK2.e;
        }
        String str4 = strE;
        File fileB = this.c.b(c3064bK2);
        boolean z = qi instanceof NI;
        if (z) {
            QK qk = QK.a;
            NI ni = (NI) qi;
            String str5 = ni.a;
            synchronized (qk) {
                QK.r = str5;
                QK.e = "";
                QK.f = "";
                QK.b = "asked";
            }
            String str6 = ni.a;
            synchronized (mk.b) {
                mk.h(LK.a(mk.d(), null, null, null, null, 0, AbstractC5868ln2.s0(str6).toString(), null, null, 223));
            }
            mk.f("user se poochha tha: " + ni.a);
            if (yj != null) {
                mk.e(yj);
            }
            mk.b("action", "asked: " + ni.a);
        } else if (qi instanceof OI) {
            OI oi = (OI) qi;
            l(c3064bK2, str, oi.a, true, set.size(), i, str4, listH);
            QK qk2 = QK.a;
            String str7 = oi.a;
            if (fileB != null) {
                fileB.getAbsolutePath();
            }
            synchronized (qk2) {
                QK.s = str7;
                QK.e = "";
                QK.f = "";
                QK.b = "done";
            }
            C8951xJ.a.j("✓ ".concat(AbstractC5868ln2.p0(80, oi.a)));
            String str8 = oi.a;
            synchronized (mk.b) {
                LK lkD = mk.d();
                mk.h(LK.a(lkD, null, AbstractC6552oM.d0(new KK(System.currentTimeMillis(), "done", AbstractC5868ln2.p0(600, str8)), lkD.b), "", null, 0, "", null, null, 153));
            }
        } else if (qi instanceof PI) {
            PI pi = (PI) qi;
            l(c3064bK2, str, pi.a, false, set.size(), i, str4, listH);
            QK.a.c(pi.a);
            C8951xJ.a.f(AbstractC5868ln2.p0(90, pi.a));
            if (yj != null) {
                mk.e(yj);
            }
            String str9 = pi.a;
            synchronized (mk.b) {
                LK lkD2 = mk.d();
                mk.h(LK.a(lkD2, null, AbstractC6552oM.d0(new KK(System.currentTimeMillis(), "fail", AbstractC5868ln2.p0(600, str9)), lkD2.b), lkD2.c, null, 0, lkD2.f, lkD2.g, null, 153));
            }
        }
        if (!z) {
            if (qi instanceof OI) {
                str3 = ((OI) qi).a;
            } else {
                str3 = qi instanceof PI ? ((PI) qi).a : "";
            }
            LJ lj = this.h;
            if (lj != null) {
                String str10 = c3064bK.b;
                String strK = AbstractC7055qD2.k(AbstractC5868ln2.p0(120, str), " -> ", AbstractC5868ln2.p0(140, str3), set.isEmpty() ^ true ? AbstractC6079mb1.e(" [", AbstractC6552oM.Q(set, ", ", null, null, null, 62), "]") : "");
                synchronized (lj) {
                    String string = AbstractC5868ln2.s0(strK).toString();
                    if (!AbstractC8011tn2.o(string)) {
                        KJ kjB = lj.b();
                        lj.e(KJ.b(kjB, null, AbstractC6552oM.d0(new JJ(System.currentTimeMillis(), AbstractC5868ln2.p0(240, string), str10), kjB.b), 1));
                    }
                }
            }
        }
        if (qi instanceof OI) {
            str2 = "DONE";
        } else if (qi instanceof PI) {
            str2 = "FAILED";
        } else {
            if (!z) {
                throw new C6288nN();
            }
            str2 = "ASKED";
        }
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("  CODE: landed as " + str2 + " after " + i + " turns");
    }

    public final void l(C3064bK c3064bK, String str, String str2, boolean z, int i, int i2, String str3, List list) throws JSONException {
        C4410gM c4410gM = this.c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        c4410gM.r(C3064bK.a(c3064bK, null, Ih3.f(list), str3, jCurrentTimeMillis, null, null, null, null, AbstractC6552oM.d0(new C2796aK(System.currentTimeMillis(), str, str2, z, i, i2, this.l), c3064bK.l), null, 6055));
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0087  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:51:0x0103 A[LOOP:0: B:49:0x00fd->B:51:0x0103, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00b7 -> B:36:0x00be). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x015f -> B:61:0x0162). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x0174 -> B:69:0x0175). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object m(defpackage.QL r18, defpackage.InterfaceC4174fU r19) {
        /*
            Method dump skipped, instruction units count: 403
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ZI.m(QL, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:151:0x0846  */
    /* JADX WARN: Code duplicated, block: B:154:0x085c A[LOOP:15: B:149:0x0840->B:154:0x085c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:48:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:58:0x0505  */
    /* JADX WARN: Code duplicated, block: B:648:0x0858 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:110:0x0648 -> B:60:0x054a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:488:0x151b -> B:489:0x153a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:525:0x164f -> B:60:0x054a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object n(defpackage.C3064bK r65, java.lang.String r66, boolean r67, defpackage.InterfaceC4174fU r68) {
        /*
            Method dump skipped, instruction units count: 6158
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ZI.n(bK, java.lang.String, boolean, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(String str, InterfaceC4174fU interfaceC4174fU) {
        VI vi;
        Object nu1;
        if (interfaceC4174fU instanceof VI) {
            vi = (VI) interfaceC4174fU;
            int i = vi.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                vi.U = i - Integer.MIN_VALUE;
            } else {
                vi = new VI(this, interfaceC4174fU);
            }
        } else {
            vi = new VI(this, interfaceC4174fU);
        }
        Object objJ = vi.S;
        XU xu = XU.O;
        int i2 = vi.U;
        try {
            if (i2 == 0) {
                Gg3.i(objJ);
                InterfaceC0555Fi0 interfaceC0555Fi0 = this.f;
                if (interfaceC0555Fi0 == null) {
                    return "\n[SYSTEM] Termux is phone par use nahi ho sakta.\n";
                }
                C8951xJ.a.k("run: ".concat(AbstractC5868ln2.p0(60, str)));
                vi.R = str;
                vi.U = 1;
                objJ = interfaceC0555Fi0.j(str, vi);
                if (objJ == xu) {
                    return xu;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = vi.R;
                Gg3.i(objJ);
            }
            nu1 = (String) objJ;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        String str2 = (String) nu1;
        return AbstractC6079mb1.f("\n[SHELL] ", str, "\n", str2 != null ? AbstractC5868ln2.p0(3000, str2) : "(koi output nahi)", "\n");
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0070  */
    /* JADX WARN: Code duplicated, block: B:22:0x00a5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:26:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:33:0x00cd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:45:0x0105 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00f2 -> B:13:0x0039). Please report as a decompilation issue!!! */
    public final Object p(AW2 aw2, SD0 sd0, InterfaceC4174fU interfaceC4174fU) {
        YI yi;
        ZI zi;
        C1799Rh1 c1799Rh1;
        YI yi2;
        ZI zi2;
        int i;
        AW2 aw3;
        SD0 sd1;
        ZI zi3;
        AW2 aw4;
        SD0 sd2;
        C1799Rh1 c1799Rh2;
        int i2;
        C0889In2 c0889In2;
        String str;
        boolean z;
        Long l;
        int i3;
        ZI zi4;
        int i4;
        Object objH;
        if (interfaceC4174fU instanceof YI) {
            yi = (YI) interfaceC4174fU;
            int i5 = yi.Y;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                yi.Y = i5 - Integer.MIN_VALUE;
                zi = this;
            } else {
                zi = this;
                yi = new YI(zi, interfaceC4174fU);
            }
        } else {
            zi = this;
            yi = new YI(zi, interfaceC4174fU);
        }
        Object obj = yi.W;
        XU xu = XU.O;
        int i6 = yi.Y;
        if (i6 == 0) {
            Gg3.i(obj);
            c1799Rh1 = new C1799Rh1(23);
            yi2 = yi;
            zi2 = zi;
            i = 0;
            aw3 = aw2;
            sd1 = sd0;
            if (AbstractC8746wY2.j(zi2.a)) {
                return null;
            }
            C2240Vn2 c2240Vn2 = zi2.b;
            String str2 = (String) aw3.P;
            String str3 = (String) aw3.Q;
            yi2.R = zi2;
            yi2.S = aw3;
            yi2.T = sd1;
            yi2.U = c1799Rh1;
            yi2.V = i;
            yi2.Y = 1;
            c2240Vn2.getClass();
            zi4 = zi2;
            i4 = i;
            objH = AbstractC5030if3.h(AbstractC5651l00.b, new C1201Ln2(str2, str3, c2240Vn2, sd1, c1799Rh1, null), yi2);
            if (objH == xu) {
                return xu;
            }
            aw4 = aw3;
            sd2 = sd1;
            c1799Rh2 = c1799Rh1;
            obj = objH;
            yi = yi2;
            zi3 = zi4;
            i2 = i4;
            c0889In2 = (C0889In2) obj;
            zi3.l = c0889In2.d();
            C8951xJ.a.g();
            str = c0889In2.a;
            if (str != null) {
                z = true;
            } else {
                z = true;
            }
            if (!z) {
                return c0889In2;
            }
            l = c0889In2.f;
            if (l != null) {
            }
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("  CODE stream: gave up — ".concat(c0889In2.d()));
            return c0889In2;
        }
        if (i6 == 1) {
            i2 = yi.V;
            c1799Rh2 = yi.U;
            sd2 = yi.T;
            aw4 = yi.S;
            zi3 = yi.R;
            Gg3.i(obj);
            c0889In2 = (C0889In2) obj;
            zi3.l = c0889In2.d();
            C8951xJ.a.g();
            str = c0889In2.a;
            if (str != null || AbstractC8011tn2.o(str)) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                return c0889In2;
            }
            l = c0889In2.f;
            if (l != null || i2 >= 6 || !AbstractC8746wY2.j(zi3.a)) {
                File file2 = AbstractC3806e6.a;
                AbstractC3806e6.c("  CODE stream: gave up — ".concat(c0889In2.d()));
                return c0889In2;
            }
            i3 = i2 + 1;
            long jLongValue = l.longValue();
            yi.R = zi3;
            yi.S = aw4;
            yi.T = sd2;
            yi.U = c1799Rh2;
            yi.V = i3;
            yi.Y = 2;
            if (zi3.e(jLongValue, yi) == xu) {
                return xu;
            }
        } else {
            if (i6 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = yi.V;
            c1799Rh2 = yi.U;
            sd2 = yi.T;
            aw4 = yi.S;
            zi3 = yi.R;
            Gg3.i(obj);
        }
        yi2 = yi;
        i = i3;
        c1799Rh1 = c1799Rh2;
        sd1 = sd2;
        aw3 = aw4;
        zi2 = zi3;
        if (AbstractC8746wY2.j(zi2.a)) {
            return null;
        }
        C2240Vn2 c2240Vn3 = zi2.b;
        String str4 = (String) aw3.P;
        String str5 = (String) aw3.Q;
        yi2.R = zi2;
        yi2.S = aw3;
        yi2.T = sd1;
        yi2.U = c1799Rh1;
        yi2.V = i;
        yi2.Y = 1;
        c2240Vn3.getClass();
        zi4 = zi2;
        i4 = i;
        objH = AbstractC5030if3.h(AbstractC5651l00.b, new C1201Ln2(str4, str5, c2240Vn3, sd1, c1799Rh1, null), yi2);
        if (objH == xu) {
            return xu;
        }
        aw4 = aw3;
        sd2 = sd1;
        c1799Rh2 = c1799Rh1;
        obj = objH;
        yi = yi2;
        zi3 = zi4;
        i2 = i4;
        c0889In2 = (C0889In2) obj;
        zi3.l = c0889In2.d();
        C8951xJ.a.g();
        str = c0889In2.a;
        if (str != null) {
            z = true;
        } else {
            z = true;
        }
        if (!z) {
            return c0889In2;
        }
        l = c0889In2.f;
        if (l != null) {
        }
        File file3 = AbstractC3806e6.a;
        AbstractC3806e6.c("  CODE stream: gave up — ".concat(c0889In2.d()));
        return c0889In2;
    }

    public final String q(C3064bK c3064bK, List list) {
        StringBuilder sb = new StringBuilder();
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : list) {
            if (XJ.c((String) obj)) {
                arrayList.add(obj);
            }
        }
        for (String str : arrayList) {
            String strL = this.c.l(c3064bK.a, str);
            if (strL != null) {
                Set set = SK.a;
                ArrayList<RK> arrayList2 = new ArrayList();
                String string = "";
                if (strL.length() == 0) {
                    arrayList2.add(new RK("empty", "file 0 characters ki hai - kuch likha hi nahi gaya", true));
                } else {
                    if (XJ.b(str)) {
                        SK.a(strL, "script", arrayList2);
                        SK.a(strL, "style", arrayList2);
                        if (AbstractC5868ln2.x(strL, "<html", true) && !AbstractC5868ln2.x(strL, "</html>", true)) {
                            arrayList2.add(new RK("no-close-html", "</html> kahin nahi hai - file adhuri kati hui lagti hai", true));
                        }
                        if (AbstractC5868ln2.x(strL, "<body", true) && !AbstractC5868ln2.x(strL, "</body>", true)) {
                            arrayList2.add(new RK("no-close-body", "</body> kahin nahi hai - file adhuri kati hui lagti hai", true));
                        }
                    }
                    if (SK.b.contains(XJ.a(str)) || XJ.b(str)) {
                        int i = 0;
                        for (int i2 = 0; i2 < strL.length(); i2++) {
                            if (strL.charAt(i2) == '{') {
                                i++;
                            }
                        }
                        int i3 = 0;
                        for (int i4 = 0; i4 < strL.length(); i4++) {
                            if (strL.charAt(i4) == '}') {
                                i3++;
                            }
                        }
                        if (i != i3) {
                            arrayList2.add(new RK("brace-mismatch", i + " bar '{' khula aur " + i3 + " bar '}' band hua" + (i > i3 ? " - lagta hai file beech me kat gayi" : ""), false));
                        }
                    }
                    String string2 = AbstractC5868ln2.u0(strL).toString();
                    RK rk = null;
                    if (string2.length() != 0) {
                        if (!SK.a.contains(Character.valueOf(AbstractC5868ln2.N(string2)))) {
                            String strJ0 = AbstractC5868ln2.j0(string2, '\n', string2);
                            int i5 = 0;
                            for (int i6 = 0; i6 < strJ0.length(); i6++) {
                                if (strJ0.charAt(i6) == '\"') {
                                    i5++;
                                }
                            }
                            int i7 = 0;
                            for (int i8 = 0; i8 < strJ0.length(); i8++) {
                                if (strJ0.charAt(i8) == '\'') {
                                    i7++;
                                }
                            }
                            rk = (i5 + i7) % 2 == 1 ? new RK("open-quote", "aakhri line pe quote khula reh gaya: ".concat(AbstractC5868ln2.q0(60, strJ0)), true) : new RK("abrupt-end", "file adhuri lag rahi hai - aakhri line: ".concat(AbstractC5868ln2.q0(60, strJ0)), false);
                        }
                    }
                    if (rk != null) {
                        arrayList2.add(rk);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    StringBuilder sbB = AbstractC2868ab2.b("FILE CHECK (", str, "):\n");
                    for (RK rk2 : arrayList2) {
                        sbB.append("- [");
                        sbB.append(rk2.a);
                        sbB.append("] ");
                        sbB.append(rk2.b);
                        if (!rk2.c) {
                            sbB.append("  (pakka nahi - khud dekh lo)");
                        }
                        sbB.append('\n');
                    }
                    string = sbB.toString();
                }
                if (!AbstractC8011tn2.o(string)) {
                    sb.append(str);
                    sb.append(": ");
                    sb.append(string);
                    sb.append('\n');
                }
            }
        }
        return AbstractC6494o8.l(sb);
    }

    public final String r(String str) {
        Object nu1;
        try {
            nu1 = this.c.s(str);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        Map map = (Map) nu1;
        if (map == null || map.isEmpty()) {
            return "";
        }
        Iterator it = map.values().iterator();
        int length = 0;
        while (it.hasNext()) {
            length += ((String) it.next()).length();
        }
        if (length > 24000) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            sb.append("--- ");
            sb.append(str2);
            sb.append(" (");
            sb.append(str3.length());
            sb.append(" chars) ---\n```");
            sb.append(XJ.d(str2));
            sb.append('\n');
            sb.append(str3);
            sb.append("\n```\n\n");
        }
        return sb.toString();
    }
}
