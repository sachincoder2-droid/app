package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class Y83 {
    public static C6986pz0 a;

    /* JADX WARN: Code duplicated, block: B:14:0x0073 A[PHI: r7
  0x0073: PHI (r7v7 java.lang.String) = (r7v4 java.lang.String), (r7v4 java.lang.String), (r7v4 java.lang.String), (r7v3 java.lang.String) binds: [B:16:0x0079, B:18:0x007c, B:20:0x0082, B:12:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
    public static final void a(S72 s72, C5412k6 c5412k6, int i, KF0 kf0, C7639sQ c7639sQ, int i2) {
        c7639sQ.d0(1716863868);
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        c7639sQ.b0(-337426410);
        boolean zG = c7639sQ.g(s72);
        Object objQ = c7639sQ.Q();
        Object obj = C6300nQ.a;
        if (zG || objQ == obj) {
            objQ = new C7555s6(s72.f, 0);
            c7639sQ.l0(objQ);
        }
        c7639sQ.r(false);
        InterfaceC6123mk1 interfaceC6123mk1D = I2.d((InterfaceC9308ye0) objQ, "hinglish", c7639sQ, 56);
        Object obj2 = (String) interfaceC6123mk1D.getValue();
        c7639sQ.b0(-337421052);
        boolean zG2 = c7639sQ.g(obj2);
        Object objQ2 = c7639sQ.Q();
        if (zG2 || objQ2 == obj) {
            C3809e62 c3809e62 = S72.g;
            String str = (String) interfaceC6123mk1D.getValue();
            c3809e62.getClass();
            QH0 qh0G = C3809e62.g(str);
            String str2 = qh0G.c;
            String str3 = qh0G.g;
            if (str3 == null || AbstractC8011tn2.o(str3)) {
                str3 = "hi-IN";
                if (qh0G.e || str2 == null || AbstractC8011tn2.o(str2)) {
                    str2 = str3;
                }
            } else {
                str2 = str3;
            }
            objQ2 = str2.equalsIgnoreCase("en-IN") ? Collections.singletonList("en-IN") : AbstractC6820pM.i(str2, "en-IN");
            c7639sQ.l0(objQ2);
        }
        List list = (List) objQ2;
        c7639sQ.r(false);
        c7639sQ.b0(-337415203);
        boolean zG3 = c7639sQ.g(list);
        Object objQ3 = c7639sQ.Q();
        if (zG3 || objQ3 == obj) {
            objQ3 = Boolean.valueOf(AbstractC1123Ku0.g(list));
            c7639sQ.l0(objQ3);
        }
        boolean zBooleanValue = ((Boolean) objQ3).booleanValue();
        c7639sQ.r(false);
        c7639sQ.b0(-337412435);
        Object objQ4 = c7639sQ.Q();
        if (objQ4 == obj) {
            objQ4 = T03.h(null, H53.Y);
            c7639sQ.l0(objQ4);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ4;
        c7639sQ.r(false);
        A03.f(Integer.valueOf(i), list, new C5948m6(context, list, interfaceC6123mk1, null), c7639sQ);
        AbstractC2904ai3.j(AbstractC6726p03.W(), AbstractC5952m63.i(R.string.settings_voice_ears_title, c7639sQ), null, null, 0L, null, false, "voice_engine.ears", ZF2.m(-1147550149, c7639sQ, new C6484o6(zBooleanValue, list, kf0, interfaceC6123mk1)), c7639sQ, 113246208, 124);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C6752p6(s72, c5412k6, i, kf0, i2, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:454:0x0798  */
    /* JADX WARN: Code duplicated, block: B:455:0x07a1  */
    /* JADX WARN: Code duplicated, block: B:458:0x07b4  */
    /* JADX WARN: Code duplicated, block: B:464:0x07e0  */
    /* JADX WARN: Code duplicated, block: B:465:0x0808  */
    /* JADX WARN: Code duplicated, block: B:466:0x0830  */
    /* JADX WARN: Code duplicated, block: B:467:0x0858  */
    /* JADX WARN: Code duplicated, block: B:468:0x0880  */
    /* JADX WARN: Code duplicated, block: B:469:0x08a8  */
    /* JADX WARN: Code duplicated, block: B:470:0x08d6  */
    /* JADX WARN: Code duplicated, block: B:471:0x08fd  */
    /* JADX WARN: Code duplicated, block: B:472:0x0924  */
    /* JADX WARN: Code duplicated, block: B:473:0x094b  */
    /* JADX WARN: Code duplicated, block: B:497:0x0b01  */
    /* JADX WARN: Code duplicated, block: B:499:0x0b08  */
    /* JADX WARN: Code duplicated, block: B:501:0x0b10  */
    /* JADX WARN: Code duplicated, block: B:506:0x0b2e  */
    /* JADX WARN: Code duplicated, block: B:512:0x0b4c  */
    /* JADX WARN: Code duplicated, block: B:514:0x0b54  */
    /* JADX WARN: Code duplicated, block: B:516:0x0b73  */
    /* JADX WARN: Code duplicated, block: B:518:0x0b7a  */
    /* JADX WARN: Code duplicated, block: B:519:0x0b7e  */
    /* JADX WARN: Code duplicated, block: B:524:0x0b9f  */
    /* JADX WARN: Code duplicated, block: B:532:0x0c72  */
    /* JADX WARN: Code duplicated, block: B:533:0x0cd1  */
    /* JADX WARN: Code duplicated, block: B:539:0x0ce9  */
    /* JADX WARN: Code duplicated, block: B:543:0x0c5d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:544:0x0c59 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:550:0x07da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:554:0x0979 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:555:0x07d1 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v68 */
    /* JADX WARN: Type inference failed for: r12v56 */
    /* JADX WARN: Type inference failed for: r12v57, types: [int] */
    /* JADX WARN: Type inference failed for: r12v70 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v3, types: [sQ] */
    /* JADX WARN: Type inference failed for: r4v111 */
    /* JADX WARN: Type inference failed for: r4v112, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v115 */
    /* JADX WARN: Type inference failed for: r5v102 */
    /* JADX WARN: Type inference failed for: r5v103 */
    /* JADX WARN: Type inference failed for: r5v104 */
    /* JADX WARN: Type inference failed for: r5v105 */
    /* JADX WARN: Type inference failed for: r5v106 */
    /* JADX WARN: Type inference failed for: r5v107 */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v40, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v59 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v63 */
    /* JADX WARN: Type inference failed for: r5v64, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v82 */
    /* JADX WARN: Type inference failed for: r5v83 */
    /* JADX WARN: Type inference failed for: r5v84 */
    public static final void b(PO0 po0, boolean z, C7639sQ c7639sQ, int i) {
        int i2;
        Iterator it;
        int i3;
        ?? A;
        int i4;
        int iF;
        int i5;
        char c;
        int i6;
        int i7;
        ?? r5;
        ArrayList arrayListA;
        int iE;
        char c2;
        ?? arrayList;
        int length;
        int i8;
        int i9;
        int i10;
        int i11;
        int iE2;
        int i12;
        int i13;
        List listSingletonList;
        int i14;
        int i15;
        int i16;
        C0742Hd c0742Hd;
        C0950Jd c0950JdG;
        int i17;
        int i18;
        C7192qj2 c7192qj2;
        MP mp;
        MP mp2;
        MP mp3;
        float f;
        int i19;
        C7639sQ c7639sQ2;
        ?? r14;
        boolean z2;
        C2527Yh1 c2527Yh1;
        MM mmA;
        int i20;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        int i21;
        ?? r2;
        ?? r4;
        boolean z3;
        int i22;
        C0950Jd c0950Jd;
        C3118bX1 c3118bX1B;
        int i23;
        AB1 ab1N2;
        InterfaceC3170bi1 interfaceC3170bi1C2;
        C4643hD0 c4643hD0;
        MP mp4;
        int i24 = 8;
        int i25 = 6;
        ?? r11 = 0;
        boolean z4 = true;
        c7639sQ.d0(-1452375820);
        int i26 = (i & 14) == 0 ? (c7639sQ.g(po0) ? 4 : 2) | i : i;
        if ((i & 112) == 0) {
            i26 |= c7639sQ.h(z) ? 32 : 16;
        }
        if ((i26 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            ZA2 za2 = z ? AbstractC8587vx2.z : AbstractC8587vx2.y;
            c7639sQ.b0(283356892);
            int i27 = i26 & 14;
            boolean z5 = i27 == 4;
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (z5 || objQ == c6536oI) {
                objQ = AbstractC5868ln2.d0(po0.b, new char[]{'\n'}, 0, 6);
                c7639sQ.l0(objQ);
            }
            List list = (List) objQ;
            c7639sQ.r(false);
            c7639sQ.b0(283358826);
            boolean z6 = i27 == 4;
            Object objQ2 = c7639sQ.Q();
            if (z6 || objQ2 == c6536oI) {
                List listL0 = AbstractC6552oM.l0(list, 400);
                Set set = AbstractC3742dr2.a;
                String str = po0.a;
                String lowerCase = AbstractC5868ln2.j0(str, '/', str).toLowerCase(Locale.ROOT);
                int i28 = 9;
                if (AbstractC8011tn2.l(lowerCase, ".gradle", false) || AbstractC8011tn2.l(lowerCase, ".gradle.kts", false)) {
                    i2 = 4;
                } else if (AbstractC8011tn2.l(lowerCase, ".kt", false) || AbstractC8011tn2.l(lowerCase, ".kts", false)) {
                    i2 = 1;
                } else if (AbstractC8011tn2.l(lowerCase, ".java", false)) {
                    i2 = 2;
                } else if (AbstractC8011tn2.l(lowerCase, ".xml", false) || AbstractC8011tn2.l(lowerCase, ".html", false) || AbstractC8011tn2.l(lowerCase, ".svg", false)) {
                    i2 = 3;
                } else if (AbstractC8011tn2.l(lowerCase, ".json", false)) {
                    i2 = 5;
                } else if (AbstractC8011tn2.l(lowerCase, ".sh", false) || AbstractC8011tn2.l(lowerCase, ".bash", false) || AbstractC8011tn2.l(lowerCase, ".zsh", false) || lowerCase.equals(".bashrc") || lowerCase.equals(".zshrc") || lowerCase.equals(".profile") || lowerCase.equals(".bash_profile")) {
                    i2 = 6;
                } else if (AbstractC8011tn2.l(lowerCase, ".py", false)) {
                    i2 = 7;
                } else {
                    i2 = (AbstractC8011tn2.l(lowerCase, ".md", false) || AbstractC8011tn2.l(lowerCase, ".markdown", false)) ? 8 : 9;
                }
                C3731dp c3731dp = new C3731dp();
                c3731dp.O = 1;
                ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(listL0, 10));
                Iterator it2 = listL0.iterator();
                while (it2.hasNext()) {
                    String str2 = (String) it2.next();
                    Set set2 = AbstractC3742dr2.a;
                    switch (AbstractC0094Ax.C(i2)) {
                        case 0:
                            it = it2;
                            A = AbstractC3742dr2.a(str2, c3731dp, AbstractC3742dr2.a, z4);
                            if (A.isEmpty()) {
                                c0950JdG = new C0950Jd(6, str2, null);
                            } else {
                                c0742Hd = new C0742Hd();
                                c0742Hd.c(str2);
                                for (C3475cr2 c3475cr2 : A) {
                                    i17 = AbstractC9316yf3.i(c3475cr2.a, 0, str2.length());
                                    i18 = AbstractC9316yf3.i(c3475cr2.b, i17, str2.length());
                                    if (i18 > i17) {
                                        switch (AbstractC0094Ax.C(c3475cr2.c)) {
                                            case 0:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.n, 0L, C1794Rg0.V, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530);
                                                break;
                                            case 1:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.o, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 2:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.p, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 3:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.q, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 4:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.l, 0L, null, new C1378Ng0(1), null, null, null, 0L, null, null, null, 0L, null, null, 65526);
                                                break;
                                            case 5:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.r, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 6:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.s, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 7:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.t, 0L, C1794Rg0.V, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530);
                                                break;
                                            case 8:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.u, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 9:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.e, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            default:
                                                throw new C6288nN();
                                        }
                                        c0742Hd.a(c7192qj2, i17, i18);
                                    }
                                }
                                c0950JdG = c0742Hd.g();
                            }
                            arrayList2.add(c0950JdG);
                            it2 = it;
                            i24 = 8;
                            i25 = 6;
                            z4 = true;
                            r11 = 0;
                            i28 = 9;
                            break;
                        case 1:
                            it = it2;
                            A = AbstractC3742dr2.a(str2, c3731dp, AbstractC3742dr2.b, false);
                            if (A.isEmpty()) {
                                c0950JdG = new C0950Jd(6, str2, null);
                            } else {
                                c0742Hd = new C0742Hd();
                                c0742Hd.c(str2);
                                while (r4.hasNext()) {
                                    i17 = AbstractC9316yf3.i(c3475cr2.a, 0, str2.length());
                                    i18 = AbstractC9316yf3.i(c3475cr2.b, i17, str2.length());
                                    if (i18 > i17) {
                                        switch (AbstractC0094Ax.C(c3475cr2.c)) {
                                            case 0:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.n, 0L, C1794Rg0.V, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530);
                                                break;
                                            case 1:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.o, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 2:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.p, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 3:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.q, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 4:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.l, 0L, null, new C1378Ng0(1), null, null, null, 0L, null, null, null, 0L, null, null, 65526);
                                                break;
                                            case 5:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.r, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 6:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.s, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 7:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.t, 0L, C1794Rg0.V, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530);
                                                break;
                                            case 8:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.u, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 9:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.e, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            default:
                                                throw new C6288nN();
                                        }
                                        c0742Hd.a(c7192qj2, i17, i18);
                                    }
                                }
                                c0950JdG = c0742Hd.g();
                            }
                            arrayList2.add(c0950JdG);
                            it2 = it;
                            i24 = 8;
                            i25 = 6;
                            z4 = true;
                            r11 = 0;
                            i28 = 9;
                            break;
                        case 2:
                            it = it2;
                            ArrayList arrayList3 = new ArrayList();
                            if (c3731dp.O == 3) {
                                int iL = AbstractC5868ln2.L(str2, "-->", 0, false, 6);
                                if (iL < 0) {
                                    List listSingletonList2 = Collections.singletonList(new C3475cr2(0, str2.length(), 5));
                                    ArrayList arrayList4 = new ArrayList();
                                    for (Object obj : listSingletonList2) {
                                        C3475cr2 c3475cr3 = (C3475cr2) obj;
                                        if (c3475cr3.b > c3475cr3.a) {
                                            arrayList4.add(obj);
                                        }
                                    }
                                    arrayListA = arrayList4;
                                    r5 = arrayListA;
                                    A = r5;
                                    if (A.isEmpty()) {
                                        c0950JdG = new C0950Jd(6, str2, null);
                                    } else {
                                        c0742Hd = new C0742Hd();
                                        c0742Hd.c(str2);
                                        while (r4.hasNext()) {
                                            i17 = AbstractC9316yf3.i(c3475cr2.a, 0, str2.length());
                                            i18 = AbstractC9316yf3.i(c3475cr2.b, i17, str2.length());
                                            if (i18 > i17) {
                                                switch (AbstractC0094Ax.C(c3475cr2.c)) {
                                                    case 0:
                                                        c7192qj2 = new C7192qj2(AbstractC8587vx2.n, 0L, C1794Rg0.V, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530);
                                                        break;
                                                    case 1:
                                                        c7192qj2 = new C7192qj2(AbstractC8587vx2.o, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                        break;
                                                    case 2:
                                                        c7192qj2 = new C7192qj2(AbstractC8587vx2.p, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                        break;
                                                    case 3:
                                                        c7192qj2 = new C7192qj2(AbstractC8587vx2.q, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                        break;
                                                    case 4:
                                                        c7192qj2 = new C7192qj2(AbstractC8587vx2.l, 0L, null, new C1378Ng0(1), null, null, null, 0L, null, null, null, 0L, null, null, 65526);
                                                        break;
                                                    case 5:
                                                        c7192qj2 = new C7192qj2(AbstractC8587vx2.r, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                        break;
                                                    case 6:
                                                        c7192qj2 = new C7192qj2(AbstractC8587vx2.s, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                        break;
                                                    case 7:
                                                        c7192qj2 = new C7192qj2(AbstractC8587vx2.t, 0L, C1794Rg0.V, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530);
                                                        break;
                                                    case 8:
                                                        c7192qj2 = new C7192qj2(AbstractC8587vx2.u, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                        break;
                                                    case 9:
                                                        c7192qj2 = new C7192qj2(AbstractC8587vx2.e, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                        break;
                                                    default:
                                                        throw new C6288nN();
                                                }
                                                c0742Hd.a(c7192qj2, i17, i18);
                                            }
                                        }
                                        c0950JdG = c0742Hd.g();
                                    }
                                    arrayList2.add(c0950JdG);
                                    it2 = it;
                                    i24 = 8;
                                    i25 = 6;
                                    z4 = true;
                                    r11 = 0;
                                    i28 = 9;
                                } else {
                                    i3 = iL + 3;
                                    arrayList3.add(new C3475cr2(0, i3, 5));
                                    c3731dp.O = 1;
                                }
                            } else {
                                i3 = 0;
                            }
                            while (true) {
                                boolean z7 = false;
                                while (true) {
                                    if (i3 < str2.length()) {
                                        char cCharAt = str2.charAt(i3);
                                        if (!z7 && str2.startsWith("<!--", i3)) {
                                            int iL2 = AbstractC5868ln2.L(str2, "-->", i3 + 4, false, 4);
                                            if (iL2 < 0) {
                                                arrayList3.add(new C3475cr2(i3, str2.length(), 5));
                                                c3731dp.O = 3;
                                                r5 = arrayList3;
                                                A = r5;
                                            } else {
                                                iF = iL2 + 3;
                                                arrayList3.add(new C3475cr2(i3, iF, 5));
                                            }
                                        } else if (z7 || cCharAt != '<') {
                                            if (z7) {
                                                if (cCharAt != '>') {
                                                    c = (str2.startsWith("/>", i3) || str2.startsWith("?>", i3)) ? '>' : '>';
                                                }
                                                if (cCharAt == c) {
                                                    i6 = i3 + 1;
                                                    i7 = 6;
                                                } else {
                                                    i6 = i3 + 2;
                                                    i7 = 6;
                                                }
                                                AbstractC9355yo2.j(i3, i6, i7, arrayList3);
                                                i3 = i6;
                                            }
                                            if (z7 && (cCharAt == '\"' || cCharAt == '\'')) {
                                                iF = AbstractC3742dr2.e(str2, i3, cCharAt);
                                                i5 = 3;
                                            } else {
                                                if (!z7) {
                                                    i4 = 1;
                                                } else if (Character.isLetter(cCharAt) || cCharAt == '_') {
                                                    iF = AbstractC3742dr2.f(i3, str2);
                                                    i5 = 7;
                                                } else {
                                                    i4 = 1;
                                                }
                                                i3 += i4;
                                            }
                                            AbstractC9355yo2.j(i3, iF, i5, arrayList3);
                                        } else {
                                            int i29 = i3 + 1;
                                            if (i29 < str2.length() && (str2.charAt(i29) == '/' || str2.charAt(i29) == '?' || str2.charAt(i29) == '!')) {
                                                i29 = i3 + 2;
                                            }
                                            int iF2 = AbstractC3742dr2.f(i29, str2);
                                            AbstractC9355yo2.j(i3, iF2, 6, arrayList3);
                                            i3 = iF2;
                                            z7 = true;
                                        }
                                        i3 = iF;
                                    } else {
                                        A = arrayList3;
                                    }
                                }
                            }
                            if (A.isEmpty()) {
                                c0950JdG = new C0950Jd(6, str2, null);
                            } else {
                                c0742Hd = new C0742Hd();
                                c0742Hd.c(str2);
                                while (r4.hasNext()) {
                                    i17 = AbstractC9316yf3.i(c3475cr2.a, 0, str2.length());
                                    i18 = AbstractC9316yf3.i(c3475cr2.b, i17, str2.length());
                                    if (i18 > i17) {
                                        switch (AbstractC0094Ax.C(c3475cr2.c)) {
                                            case 0:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.n, 0L, C1794Rg0.V, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530);
                                                break;
                                            case 1:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.o, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 2:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.p, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 3:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.q, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 4:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.l, 0L, null, new C1378Ng0(1), null, null, null, 0L, null, null, null, 0L, null, null, 65526);
                                                break;
                                            case 5:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.r, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 6:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.s, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 7:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.t, 0L, C1794Rg0.V, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530);
                                                break;
                                            case 8:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.u, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 9:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.e, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            default:
                                                throw new C6288nN();
                                        }
                                        c0742Hd.a(c7192qj2, i17, i18);
                                    }
                                }
                                c0950JdG = c0742Hd.g();
                            }
                            arrayList2.add(c0950JdG);
                            it2 = it;
                            i24 = 8;
                            i25 = 6;
                            z4 = true;
                            r11 = 0;
                            i28 = 9;
                            break;
                        case 3:
                            it = it2;
                            arrayListA = AbstractC3742dr2.a(str2, c3731dp, AbstractC3742dr2.c, true);
                            r5 = arrayListA;
                            A = r5;
                            if (A.isEmpty()) {
                                c0950JdG = new C0950Jd(6, str2, null);
                            } else {
                                c0742Hd = new C0742Hd();
                                c0742Hd.c(str2);
                                while (r4.hasNext()) {
                                    i17 = AbstractC9316yf3.i(c3475cr2.a, 0, str2.length());
                                    i18 = AbstractC9316yf3.i(c3475cr2.b, i17, str2.length());
                                    if (i18 > i17) {
                                        switch (AbstractC0094Ax.C(c3475cr2.c)) {
                                            case 0:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.n, 0L, C1794Rg0.V, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530);
                                                break;
                                            case 1:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.o, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 2:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.p, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 3:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.q, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 4:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.l, 0L, null, new C1378Ng0(1), null, null, null, 0L, null, null, null, 0L, null, null, 65526);
                                                break;
                                            case 5:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.r, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 6:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.s, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 7:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.t, 0L, C1794Rg0.V, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530);
                                                break;
                                            case 8:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.u, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 9:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.e, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            default:
                                                throw new C6288nN();
                                        }
                                        c0742Hd.a(c7192qj2, i17, i18);
                                    }
                                }
                                c0950JdG = c0742Hd.g();
                            }
                            arrayList2.add(c0950JdG);
                            it2 = it;
                            i24 = 8;
                            i25 = 6;
                            z4 = true;
                            r11 = 0;
                            i28 = 9;
                            break;
                        case 4:
                            it = it2;
                            ArrayList arrayList5 = new ArrayList();
                            int i30 = 0;
                            while (i30 < str2.length()) {
                                char cCharAt2 = str2.charAt(i30);
                                if (cCharAt2 == '\"') {
                                    iE = AbstractC3742dr2.e(str2, i30, '\"');
                                    int i31 = iE;
                                    while (i31 < str2.length() && str2.charAt(i31) == ' ') {
                                        i31++;
                                    }
                                    arrayList5.add(new C3475cr2(i30, iE, (i31 >= str2.length() || str2.charAt(i31) != ':') ? 3 : 7));
                                } else if (cCharAt2 == '-' || Character.isDigit(cCharAt2)) {
                                    if (cCharAt2 == '-') {
                                        int i32 = i30 + 1;
                                        if (i32 >= str2.length() || !Character.isDigit(str2.charAt(i32))) {
                                            i30 = i32;
                                        } else {
                                            c2 = '-';
                                        }
                                    } else {
                                        c2 = '-';
                                    }
                                    iE = AbstractC3742dr2.d((cCharAt2 == c2 ? 1 : 0) + i30, str2);
                                    AbstractC9355yo2.j(i30, iE, 4, arrayList5);
                                } else if (AbstractC3742dr2.c(cCharAt2)) {
                                    iE = AbstractC3742dr2.g(i30, str2);
                                    if (AbstractC3742dr2.d.contains(str2.substring(i30, iE))) {
                                        AbstractC9355yo2.j(i30, iE, 1, arrayList5);
                                    }
                                } else {
                                    i30++;
                                }
                                i30 = iE;
                            }
                            arrayListA = arrayList5;
                            r5 = arrayListA;
                            A = r5;
                            if (A.isEmpty()) {
                                c0950JdG = new C0950Jd(6, str2, null);
                            } else {
                                c0742Hd = new C0742Hd();
                                c0742Hd.c(str2);
                                while (r4.hasNext()) {
                                    i17 = AbstractC9316yf3.i(c3475cr2.a, 0, str2.length());
                                    i18 = AbstractC9316yf3.i(c3475cr2.b, i17, str2.length());
                                    if (i18 > i17) {
                                        switch (AbstractC0094Ax.C(c3475cr2.c)) {
                                            case 0:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.n, 0L, C1794Rg0.V, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530);
                                                break;
                                            case 1:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.o, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 2:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.p, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 3:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.q, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 4:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.l, 0L, null, new C1378Ng0(1), null, null, null, 0L, null, null, null, 0L, null, null, 65526);
                                                break;
                                            case 5:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.r, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 6:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.s, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 7:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.t, 0L, C1794Rg0.V, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530);
                                                break;
                                            case 8:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.u, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 9:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.e, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            default:
                                                throw new C6288nN();
                                        }
                                        c0742Hd.a(c7192qj2, i17, i18);
                                    }
                                }
                                c0950JdG = c0742Hd.g();
                            }
                            arrayList2.add(c0950JdG);
                            it2 = it;
                            i24 = 8;
                            i25 = 6;
                            z4 = true;
                            r11 = 0;
                            i28 = 9;
                            break;
                        case 5:
                            it = it2;
                            arrayList = new ArrayList();
                            int i33 = 0;
                            while (true) {
                                if (i33 < str2.length()) {
                                    char cCharAt3 = str2.charAt(i33);
                                    if (cCharAt3 == '#') {
                                        if (i33 != 0) {
                                            int i34 = i33 - 1;
                                            if (str2.charAt(i34) != ' ') {
                                                if (str2.charAt(i34) == '\t' || str2.charAt(i34) == ';') {
                                                }
                                            }
                                            arrayList.add(new C3475cr2(i33, str2.length(), 5));
                                        }
                                        arrayList.add(new C3475cr2(i33, str2.length(), 5));
                                    }
                                    if (cCharAt3 == '\'') {
                                        int iK = AbstractC5868ln2.K(str2, '\'', i33 + 1, false, 4);
                                        length = iK < 0 ? str2.length() : iK + 1;
                                        i8 = 3;
                                    } else {
                                        i8 = 3;
                                        if (cCharAt3 == '\"') {
                                            length = AbstractC3742dr2.e(str2, i33, '\"');
                                        } else if (cCharAt3 == '$' && (i10 = i33 + 1) < str2.length() && (str2.charAt(i10) == '{' || str2.charAt(i10) == '(' || AbstractC3742dr2.c(str2.charAt(i10)) || Character.isDigit(str2.charAt(i10)))) {
                                            char cCharAt4 = str2.charAt(i10);
                                            if (cCharAt4 == '{') {
                                                i9 = 2;
                                                int iK2 = AbstractC5868ln2.K(str2, '}', i33 + 2, false, 4);
                                                length = iK2 < 0 ? str2.length() : iK2 + 1;
                                            } else {
                                                i9 = 2;
                                                length = cCharAt4 == '(' ? i33 + 2 : AbstractC3742dr2.g(i10, str2);
                                            }
                                            AbstractC9355yo2.j(i33, length, i9, arrayList);
                                            i33 = length;
                                        } else if (Character.isDigit(cCharAt3) && (i33 == 0 || !AbstractC3742dr2.b(str2.charAt(i33 - 1)))) {
                                            length = AbstractC3742dr2.d(i33, str2);
                                            i9 = 4;
                                            AbstractC9355yo2.j(i33, length, i9, arrayList);
                                            i33 = length;
                                        } else if (AbstractC3742dr2.c(cCharAt3)) {
                                            length = i33;
                                            while (length < str2.length() && (AbstractC3742dr2.b(str2.charAt(length)) || str2.charAt(length) == '-')) {
                                                length++;
                                            }
                                            i9 = 1;
                                            if (AbstractC3742dr2.e.contains(str2.substring(i33, length)) && (i33 == 0 || !AbstractC3742dr2.b(str2.charAt(i33 - 1)))) {
                                                AbstractC9355yo2.j(i33, length, i9, arrayList);
                                            }
                                            i33 = length;
                                        } else if (cCharAt3 == '|' || cCharAt3 == '&' || cCharAt3 == ';' || cCharAt3 == '>' || cCharAt3 == '<') {
                                            int i35 = i33 + 1;
                                            arrayList.add(new C3475cr2(i33, i35, 10));
                                            i33 = i35;
                                        } else {
                                            i33++;
                                        }
                                    }
                                    AbstractC9355yo2.j(i33, length, i8, arrayList);
                                    i33 = length;
                                }
                                r5 = arrayList;
                                A = r5;
                                if (A.isEmpty()) {
                                    c0950JdG = new C0950Jd(6, str2, null);
                                } else {
                                    c0742Hd = new C0742Hd();
                                    c0742Hd.c(str2);
                                    while (r4.hasNext()) {
                                        i17 = AbstractC9316yf3.i(c3475cr2.a, 0, str2.length());
                                        i18 = AbstractC9316yf3.i(c3475cr2.b, i17, str2.length());
                                        if (i18 > i17) {
                                            switch (AbstractC0094Ax.C(c3475cr2.c)) {
                                                case 0:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.n, 0L, C1794Rg0.V, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530);
                                                    break;
                                                case 1:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.o, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                    break;
                                                case 2:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.p, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                    break;
                                                case 3:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.q, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                    break;
                                                case 4:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.l, 0L, null, new C1378Ng0(1), null, null, null, 0L, null, null, null, 0L, null, null, 65526);
                                                    break;
                                                case 5:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.r, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                    break;
                                                case 6:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.s, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                    break;
                                                case 7:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.t, 0L, C1794Rg0.V, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530);
                                                    break;
                                                case 8:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.u, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                    break;
                                                case 9:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.e, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                    break;
                                                default:
                                                    throw new C6288nN();
                                            }
                                            c0742Hd.a(c7192qj2, i17, i18);
                                        }
                                    }
                                    c0950JdG = c0742Hd.g();
                                }
                                arrayList2.add(c0950JdG);
                                it2 = it;
                                i24 = 8;
                                i25 = 6;
                                z4 = true;
                                r11 = 0;
                                i28 = 9;
                                break;
                            }
                            break;
                        case 6:
                            ArrayList arrayList6 = new ArrayList();
                            int i36 = c3731dp.O;
                            if (i36 == 4 || i36 == 5) {
                                int iL3 = AbstractC5868ln2.L(str2, i36 == 4 ? "\"\"\"" : "'''", 0, false, 6);
                                if (iL3 < 0) {
                                    List listSingletonList3 = Collections.singletonList(new C3475cr2(0, str2.length(), 3));
                                    ArrayList arrayList7 = new ArrayList();
                                    for (Object obj2 : listSingletonList3) {
                                        C3475cr2 c3475cr4 = (C3475cr2) obj2;
                                        if (c3475cr4.b > c3475cr4.a) {
                                            arrayList7.add(obj2);
                                        }
                                    }
                                    arrayList = arrayList7;
                                } else {
                                    i11 = iL3 + 3;
                                    arrayList6.add(new C3475cr2(0, i11, 3));
                                    c3731dp.O = 1;
                                }
                                it = it2;
                                r5 = arrayList;
                                A = r5;
                                if (A.isEmpty()) {
                                    c0950JdG = new C0950Jd(6, str2, null);
                                } else {
                                    c0742Hd = new C0742Hd();
                                    c0742Hd.c(str2);
                                    while (r4.hasNext()) {
                                        i17 = AbstractC9316yf3.i(c3475cr2.a, 0, str2.length());
                                        i18 = AbstractC9316yf3.i(c3475cr2.b, i17, str2.length());
                                        if (i18 > i17) {
                                            switch (AbstractC0094Ax.C(c3475cr2.c)) {
                                                case 0:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.n, 0L, C1794Rg0.V, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530);
                                                    break;
                                                case 1:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.o, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                    break;
                                                case 2:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.p, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                    break;
                                                case 3:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.q, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                    break;
                                                case 4:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.l, 0L, null, new C1378Ng0(1), null, null, null, 0L, null, null, null, 0L, null, null, 65526);
                                                    break;
                                                case 5:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.r, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                    break;
                                                case 6:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.s, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                    break;
                                                case 7:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.t, 0L, C1794Rg0.V, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530);
                                                    break;
                                                case 8:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.u, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                    break;
                                                case 9:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.e, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                    break;
                                                default:
                                                    throw new C6288nN();
                                            }
                                            c0742Hd.a(c7192qj2, i17, i18);
                                        }
                                    }
                                    c0950JdG = c0742Hd.g();
                                }
                                arrayList2.add(c0950JdG);
                                it2 = it;
                                i24 = 8;
                                i25 = 6;
                                z4 = true;
                                r11 = 0;
                                i28 = 9;
                            } else {
                                i11 = 0;
                            }
                            while (true) {
                                if (i11 < str2.length()) {
                                    char cCharAt5 = str2.charAt(i11);
                                    if (cCharAt5 == '#') {
                                        arrayList6.add(new C3475cr2(i11, str2.length(), 5));
                                        arrayList = arrayList6;
                                        it = it2;
                                        r5 = arrayList;
                                        A = r5;
                                        if (A.isEmpty()) {
                                            c0950JdG = new C0950Jd(6, str2, null);
                                        } else {
                                            c0742Hd = new C0742Hd();
                                            c0742Hd.c(str2);
                                            while (r4.hasNext()) {
                                                i17 = AbstractC9316yf3.i(c3475cr2.a, 0, str2.length());
                                                i18 = AbstractC9316yf3.i(c3475cr2.b, i17, str2.length());
                                                if (i18 > i17) {
                                                    switch (AbstractC0094Ax.C(c3475cr2.c)) {
                                                        case 0:
                                                            c7192qj2 = new C7192qj2(AbstractC8587vx2.n, 0L, C1794Rg0.V, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530);
                                                            break;
                                                        case 1:
                                                            c7192qj2 = new C7192qj2(AbstractC8587vx2.o, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                            break;
                                                        case 2:
                                                            c7192qj2 = new C7192qj2(AbstractC8587vx2.p, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                            break;
                                                        case 3:
                                                            c7192qj2 = new C7192qj2(AbstractC8587vx2.q, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                            break;
                                                        case 4:
                                                            c7192qj2 = new C7192qj2(AbstractC8587vx2.l, 0L, null, new C1378Ng0(1), null, null, null, 0L, null, null, null, 0L, null, null, 65526);
                                                            break;
                                                        case 5:
                                                            c7192qj2 = new C7192qj2(AbstractC8587vx2.r, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                            break;
                                                        case 6:
                                                            c7192qj2 = new C7192qj2(AbstractC8587vx2.s, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                            break;
                                                        case 7:
                                                            c7192qj2 = new C7192qj2(AbstractC8587vx2.t, 0L, C1794Rg0.V, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530);
                                                            break;
                                                        case 8:
                                                            c7192qj2 = new C7192qj2(AbstractC8587vx2.u, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                            break;
                                                        case 9:
                                                            c7192qj2 = new C7192qj2(AbstractC8587vx2.e, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                            break;
                                                        default:
                                                            throw new C6288nN();
                                                    }
                                                    c0742Hd.a(c7192qj2, i17, i18);
                                                }
                                            }
                                            c0950JdG = c0742Hd.g();
                                        }
                                        arrayList2.add(c0950JdG);
                                        it2 = it;
                                        i24 = 8;
                                        i25 = 6;
                                        z4 = true;
                                        r11 = 0;
                                        i28 = 9;
                                        break;
                                    } else if (str2.startsWith("\"\"\"", i11) || str2.startsWith("'''", i11)) {
                                        int i37 = i11 + 3;
                                        String strSubstring = str2.substring(i11, i37);
                                        it = it2;
                                        int iL4 = AbstractC5868ln2.L(str2, strSubstring, i37, false, 4);
                                        if (iL4 < 0) {
                                            arrayList6.add(new C3475cr2(i11, str2.length(), 3));
                                            c3731dp.O = strSubstring.charAt(0) == '\"' ? 4 : 5;
                                        } else {
                                            int i38 = iL4 + 3;
                                            arrayList6.add(new C3475cr2(i11, i38, 3));
                                            i11 = i38;
                                            it2 = it;
                                        }
                                    } else if (cCharAt5 == '\"' || cCharAt5 == '\'') {
                                        iE2 = AbstractC3742dr2.e(str2, i11, cCharAt5);
                                        i12 = 3;
                                        AbstractC9355yo2.j(i11, iE2, i12, arrayList6);
                                        i11 = iE2;
                                    } else {
                                        if (cCharAt5 == '@' && (i13 = i11 + 1) < str2.length() && Character.isLetter(str2.charAt(i13))) {
                                            iE2 = AbstractC3742dr2.g(i13, str2);
                                            i12 = 2;
                                        } else if (Character.isDigit(cCharAt5) && (i11 == 0 || !AbstractC3742dr2.b(str2.charAt(i11 - 1)))) {
                                            iE2 = AbstractC3742dr2.d(i11, str2);
                                            i12 = 4;
                                        } else if (AbstractC3742dr2.c(cCharAt5)) {
                                            iE2 = AbstractC3742dr2.g(i11, str2);
                                            String strSubstring2 = str2.substring(i11, iE2);
                                            if (AbstractC3742dr2.f.contains(strSubstring2)) {
                                                AbstractC9355yo2.j(i11, iE2, 1, arrayList6);
                                            } else if (Character.isUpperCase(strSubstring2.charAt(0))) {
                                                i12 = 2;
                                            }
                                            i11 = iE2;
                                        } else {
                                            i11++;
                                        }
                                        AbstractC9355yo2.j(i11, iE2, i12, arrayList6);
                                        i11 = iE2;
                                    }
                                } else {
                                    it = it2;
                                }
                                arrayList = arrayList6;
                                r5 = arrayList;
                                A = r5;
                                if (A.isEmpty()) {
                                    c0950JdG = new C0950Jd(6, str2, null);
                                } else {
                                    c0742Hd = new C0742Hd();
                                    c0742Hd.c(str2);
                                    while (r4.hasNext()) {
                                        i17 = AbstractC9316yf3.i(c3475cr2.a, 0, str2.length());
                                        i18 = AbstractC9316yf3.i(c3475cr2.b, i17, str2.length());
                                        if (i18 > i17) {
                                            switch (AbstractC0094Ax.C(c3475cr2.c)) {
                                                case 0:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.n, 0L, C1794Rg0.V, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530);
                                                    break;
                                                case 1:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.o, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                    break;
                                                case 2:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.p, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                    break;
                                                case 3:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.q, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                    break;
                                                case 4:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.l, 0L, null, new C1378Ng0(1), null, null, null, 0L, null, null, null, 0L, null, null, 65526);
                                                    break;
                                                case 5:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.r, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                    break;
                                                case 6:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.s, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                    break;
                                                case 7:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.t, 0L, C1794Rg0.V, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530);
                                                    break;
                                                case 8:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.u, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                    break;
                                                case 9:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.e, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                    break;
                                                default:
                                                    throw new C6288nN();
                                            }
                                            c0742Hd.a(c7192qj2, i17, i18);
                                        }
                                    }
                                    c0950JdG = c0742Hd.g();
                                }
                                arrayList2.add(c0950JdG);
                                it2 = it;
                                i24 = 8;
                                i25 = 6;
                                z4 = true;
                                r11 = 0;
                                i28 = 9;
                                break;
                            }
                            break;
                        case 7:
                            ?? string = AbstractC5868ln2.w0(str2).toString();
                            if (AbstractC8011tn2.u(string, "```", r11) || AbstractC8011tn2.u(string, "~~~", r11)) {
                                c3731dp.O = c3731dp.O == 6 ? 1 : 6;
                                listSingletonList = Collections.singletonList(new C3475cr2(0, str2.length(), 9));
                            } else {
                                if (c3731dp.O == i25) {
                                    List listSingletonList4 = Collections.singletonList(new C3475cr2(r11, str2.length(), i28));
                                    ArrayList arrayList8 = new ArrayList();
                                    for (Object obj3 : listSingletonList4) {
                                        C3475cr2 c3475cr5 = (C3475cr2) obj3;
                                        if (c3475cr5.b > c3475cr5.a) {
                                            arrayList8.add(obj3);
                                        }
                                    }
                                    arrayList = arrayList8;
                                } else if (AbstractC8011tn2.u(string, "#", r11)) {
                                    arrayList = Collections.singletonList(new C3475cr2(r11, str2.length(), i24));
                                } else {
                                    ArrayList arrayList9 = new ArrayList();
                                    int length2 = str2.length() - string.length();
                                    if (AbstractC8011tn2.u(string, "- ", r11) || AbstractC8011tn2.u(string, "* ", r11) || AbstractC8011tn2.u(string, "> ", r11)) {
                                        i14 = 1;
                                        arrayList9.add(new C3475cr2(length2, length2 + 1, 10));
                                    } else {
                                        ?? r12 = r11;
                                        while (r12 < string.length() && Character.isDigit(string.charAt(r12))) {
                                            r12++;
                                        }
                                        if (r12 <= 0 || (i16 = r12 + 1) >= string.length()) {
                                            i14 = 1;
                                        } else if (string.charAt(r12) == '.' && string.charAt(i16) == ' ') {
                                            i14 = 1;
                                            arrayList9.add(new C3475cr2(length2, r12 + length2 + 1, 10));
                                        } else {
                                            i14 = 1;
                                        }
                                    }
                                    int i39 = 0;
                                    while (i39 < str2.length()) {
                                        if (str2.charAt(i39) == '`') {
                                            int iK3 = AbstractC5868ln2.K(str2, '`', i39 + 1, false, 4);
                                            if (iK3 >= 0) {
                                                int i40 = iK3 + i14;
                                                arrayList9.add(new C3475cr2(i39, i40, 9));
                                                i39 = i40;
                                                i14 = 1;
                                            } else {
                                                listSingletonList = AbstractC6552oM.k0(arrayList9, new O92(10));
                                            }
                                        } else {
                                            if (str2.startsWith("**", i39)) {
                                                int iL5 = AbstractC5868ln2.L(str2, "**", i39 + 2, false, 4);
                                                if (iL5 >= 0) {
                                                    int i41 = iL5 + 2;
                                                    i15 = 1;
                                                    arrayList9.add(new C3475cr2(i39, i41, 1));
                                                    i39 = i41;
                                                } else {
                                                    listSingletonList = AbstractC6552oM.k0(arrayList9, new O92(10));
                                                }
                                            } else {
                                                i15 = 1;
                                                i39++;
                                            }
                                            i14 = i15;
                                        }
                                    }
                                    listSingletonList = AbstractC6552oM.k0(arrayList9, new O92(10));
                                }
                                it = it2;
                                r5 = arrayList;
                                A = r5;
                                if (A.isEmpty()) {
                                    c0950JdG = new C0950Jd(6, str2, null);
                                } else {
                                    c0742Hd = new C0742Hd();
                                    c0742Hd.c(str2);
                                    while (r4.hasNext()) {
                                        i17 = AbstractC9316yf3.i(c3475cr2.a, 0, str2.length());
                                        i18 = AbstractC9316yf3.i(c3475cr2.b, i17, str2.length());
                                        if (i18 > i17) {
                                            switch (AbstractC0094Ax.C(c3475cr2.c)) {
                                                case 0:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.n, 0L, C1794Rg0.V, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530);
                                                    break;
                                                case 1:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.o, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                    break;
                                                case 2:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.p, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                    break;
                                                case 3:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.q, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                    break;
                                                case 4:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.l, 0L, null, new C1378Ng0(1), null, null, null, 0L, null, null, null, 0L, null, null, 65526);
                                                    break;
                                                case 5:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.r, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                    break;
                                                case 6:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.s, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                    break;
                                                case 7:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.t, 0L, C1794Rg0.V, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530);
                                                    break;
                                                case 8:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.u, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                    break;
                                                case 9:
                                                    c7192qj2 = new C7192qj2(AbstractC8587vx2.e, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                    break;
                                                default:
                                                    throw new C6288nN();
                                            }
                                            c0742Hd.a(c7192qj2, i17, i18);
                                        }
                                    }
                                    c0950JdG = c0742Hd.g();
                                }
                                arrayList2.add(c0950JdG);
                                it2 = it;
                                i24 = 8;
                                i25 = 6;
                                z4 = true;
                                r11 = 0;
                                i28 = 9;
                            }
                            arrayList = listSingletonList;
                            it = it2;
                            r5 = arrayList;
                            A = r5;
                            if (A.isEmpty()) {
                                c0950JdG = new C0950Jd(6, str2, null);
                            } else {
                                c0742Hd = new C0742Hd();
                                c0742Hd.c(str2);
                                while (r4.hasNext()) {
                                    i17 = AbstractC9316yf3.i(c3475cr2.a, 0, str2.length());
                                    i18 = AbstractC9316yf3.i(c3475cr2.b, i17, str2.length());
                                    if (i18 > i17) {
                                        switch (AbstractC0094Ax.C(c3475cr2.c)) {
                                            case 0:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.n, 0L, C1794Rg0.V, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530);
                                                break;
                                            case 1:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.o, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 2:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.p, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 3:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.q, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 4:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.l, 0L, null, new C1378Ng0(1), null, null, null, 0L, null, null, null, 0L, null, null, 65526);
                                                break;
                                            case 5:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.r, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 6:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.s, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 7:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.t, 0L, C1794Rg0.V, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530);
                                                break;
                                            case 8:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.u, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 9:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.e, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            default:
                                                throw new C6288nN();
                                        }
                                        c0742Hd.a(c7192qj2, i17, i18);
                                    }
                                }
                                c0950JdG = c0742Hd.g();
                            }
                            arrayList2.add(c0950JdG);
                            it2 = it;
                            i24 = 8;
                            i25 = 6;
                            z4 = true;
                            r11 = 0;
                            i28 = 9;
                            break;
                        case 8:
                            arrayList = Q50.O;
                            it = it2;
                            r5 = arrayList;
                            A = r5;
                            if (A.isEmpty()) {
                                c0950JdG = new C0950Jd(6, str2, null);
                            } else {
                                c0742Hd = new C0742Hd();
                                c0742Hd.c(str2);
                                while (r4.hasNext()) {
                                    i17 = AbstractC9316yf3.i(c3475cr2.a, 0, str2.length());
                                    i18 = AbstractC9316yf3.i(c3475cr2.b, i17, str2.length());
                                    if (i18 > i17) {
                                        switch (AbstractC0094Ax.C(c3475cr2.c)) {
                                            case 0:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.n, 0L, C1794Rg0.V, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530);
                                                break;
                                            case 1:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.o, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 2:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.p, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 3:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.q, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 4:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.l, 0L, null, new C1378Ng0(1), null, null, null, 0L, null, null, null, 0L, null, null, 65526);
                                                break;
                                            case 5:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.r, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 6:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.s, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 7:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.t, 0L, C1794Rg0.V, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530);
                                                break;
                                            case 8:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.u, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            case 9:
                                                c7192qj2 = new C7192qj2(AbstractC8587vx2.e, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                                break;
                                            default:
                                                throw new C6288nN();
                                        }
                                        c0742Hd.a(c7192qj2, i17, i18);
                                    }
                                }
                                c0950JdG = c0742Hd.g();
                            }
                            arrayList2.add(c0950JdG);
                            it2 = it;
                            i24 = 8;
                            i25 = 6;
                            z4 = true;
                            r11 = 0;
                            i28 = 9;
                            break;
                        default:
                            throw new C6288nN();
                    }
                }
                c7639sQ.l0(arrayList2);
                objQ2 = arrayList2;
            }
            List list2 = (List) objQ2;
            c7639sQ.r(false);
            int size = list.size();
            if (size > 400) {
                size = 400;
            }
            int length3 = String.valueOf(size).length();
            C2527Yh1 c2527Yh2 = C2527Yh1.b;
            float f2 = 6;
            float f3 = 8;
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(d.d(a.o(c2527Yh2, 0.0f, f2, 1), 1.0f), RW1.b(f3));
            long j = AbstractC8587vx2.w;
            GD0 gd0 = AbstractC5416k63.a;
            InterfaceC3170bi1 interfaceC3170bi1B = C4401gJ2.b(1, AbstractC8587vx2.c, androidx.compose.foundation.a.b(interfaceC3170bi1A, j, gd0), RW1.b(f3));
            C6536oI c6536oI2 = AbstractC8255ui.c;
            C1206Lp c1206Lp = C8289uq0.a0;
            MM mmA2 = KM.a(c6536oI2, c1206Lp, c7639sQ, 0);
            int i42 = c7639sQ.P;
            AB1 ab1N3 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD1 = C4962iQ.b;
            boolean z8 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z8) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD1);
            } else {
                c7639sQ.o0();
            }
            MP mp5 = C4962iQ.f;
            Ve3.g(c7639sQ, mp5, mmA2);
            MP mp6 = C4962iQ.e;
            Ve3.g(c7639sQ, mp6, ab1N3);
            MP mp7 = C4962iQ.g;
            if (c7639sQ.O) {
                mp = mp6;
            } else {
                mp = mp6;
                if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i42))) {
                }
                mp2 = C4962iQ.d;
                Ve3.g(c7639sQ, mp2, interfaceC3170bi1C3);
                String strJ = AbstractC5952m63.j(R.string.toolsui_term_file, new Object[]{po0.a}, c7639sQ);
                ZA2 za2B = ZA2.b(za2, AbstractC8587vx2.e, 0L, C1794Rg0.V, null, null, null, 0L, null, 0, 0L, null, null, 16777210);
                InterfaceC3170bi1 interfaceC3170bi1B2 = androidx.compose.foundation.a.b(d.d(c2527Yh2, 1.0f), AbstractC8587vx2.b, gd0);
                float f4 = 10;
                mp3 = mp;
                f = f4;
                i19 = length3;
                DA2.b(strJ, a.n(interfaceC3170bi1B2, f4, f2), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B, c7639sQ, 0, 0, 65532);
                c7639sQ2 = c7639sQ;
                r14 = 0;
                z2 = true;
                c2527Yh1 = c2527Yh2;
                InterfaceC3170bi1 interfaceC3170bi1N = a.n(AbstractC9058xh3.b(c2527Yh1, AbstractC9058xh3.c(0, c7639sQ2, 0, 1)), f3, f2);
                mmA = KM.a(c6536oI2, c1206Lp, c7639sQ2, 0);
                i20 = c7639sQ2.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1N);
                if (z8) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ2.O) {
                    c7639sQ2.m(c4643hD1);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ2, mp5, mmA);
                Ve3.g(c7639sQ2, mp3, ab1N);
                if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i20))) {
                    AbstractC6494o8.n(i20, c7639sQ2, i20, mp7);
                }
                Ve3.g(c7639sQ2, mp2, interfaceC3170bi1C);
                c7639sQ2.b0(987596910);
                i21 = 0;
                r2 = c7639sQ2;
                for (Object obj4 : list2) {
                    i22 = i21 + 1;
                    if (i21 >= 0) {
                        AbstractC6820pM.q();
                        throw null;
                    }
                    c0950Jd = (C0950Jd) obj4;
                    c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.X, r2, r14);
                    i23 = r2.P;
                    ab1N2 = c7639sQ.n();
                    interfaceC3170bi1C2 = AbstractC3172bi3.c(r2, c2527Yh1);
                    InterfaceC5228jQ.g.getClass();
                    c4643hD0 = C4962iQ.b;
                    if (z8) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (r2.O) {
                        r2.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(r2, C4962iQ.f, c3118bX1B);
                    Ve3.g(r2, C4962iQ.e, ab1N2);
                    mp4 = C4962iQ.g;
                    if (r2.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i23))) {
                        AbstractC6494o8.n(i23, r2, i23, mp4);
                    }
                    Ve3.g(r2, C4962iQ.d, interfaceC3170bi1C2);
                    int i43 = i19;
                    C2527Yh1 c2527Yh3 = c2527Yh1;
                    DA2.b(AbstractC5868ln2.U(String.valueOf(i22), i43, ' '), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZA2.b(za2, AbstractC8587vx2.v, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), c7639sQ, 0, 0, 65534);
                    float f5 = f;
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh3, f5));
                    DA2.c(c0950Jd, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, za2, c7639sQ, 0, 384, 126974);
                    C7639sQ c7639sQ3 = c7639sQ;
                    z2 = true;
                    c7639sQ3.r(true);
                    i19 = i43;
                    f = f5;
                    c2527Yh1 = c2527Yh3;
                    i21 = i22;
                    r14 = 0;
                    r2 = c7639sQ3;
                }
                r2.r(r14);
                r2.b0(987609350);
                if (list.size() > 400) {
                    DA2.b(AbstractC1329Mu.g("… (+", list.size() - 400, ")"), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZA2.b(za2, AbstractC8587vx2.l, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), c7639sQ, 0, 0, 65534);
                    z3 = true;
                    r4 = 0;
                } else {
                    r4 = r14;
                    z3 = z2;
                }
                AbstractC9355yo2.l(c7639sQ, r4, z3, z3);
            }
            AbstractC6494o8.n(i42, c7639sQ, i42, mp7);
            mp2 = C4962iQ.d;
            Ve3.g(c7639sQ, mp2, interfaceC3170bi1C3);
            String strJ2 = AbstractC5952m63.j(R.string.toolsui_term_file, new Object[]{po0.a}, c7639sQ);
            ZA2 za2B2 = ZA2.b(za2, AbstractC8587vx2.e, 0L, C1794Rg0.V, null, null, null, 0L, null, 0, 0L, null, null, 16777210);
            InterfaceC3170bi1 interfaceC3170bi1B3 = androidx.compose.foundation.a.b(d.d(c2527Yh2, 1.0f), AbstractC8587vx2.b, gd0);
            float f6 = 10;
            mp3 = mp;
            f = f6;
            i19 = length3;
            DA2.b(strJ2, a.n(interfaceC3170bi1B3, f6, f2), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B2, c7639sQ, 0, 0, 65532);
            c7639sQ2 = c7639sQ;
            r14 = 0;
            z2 = true;
            c2527Yh1 = c2527Yh2;
            InterfaceC3170bi1 interfaceC3170bi1N2 = a.n(AbstractC9058xh3.b(c2527Yh1, AbstractC9058xh3.c(0, c7639sQ2, 0, 1)), f3, f2);
            mmA = KM.a(c6536oI2, c1206Lp, c7639sQ2, 0);
            i20 = c7639sQ2.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1N2);
            if (z8) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ2.O) {
                c7639sQ2.m(c4643hD1);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ2, mp5, mmA);
            Ve3.g(c7639sQ2, mp3, ab1N);
            if (c7639sQ2.O) {
                AbstractC6494o8.n(i20, c7639sQ2, i20, mp7);
            } else {
                AbstractC6494o8.n(i20, c7639sQ2, i20, mp7);
            }
            Ve3.g(c7639sQ2, mp2, interfaceC3170bi1C);
            c7639sQ2.b0(987596910);
            i21 = 0;
            r2 = c7639sQ2;
            while (r39.hasNext()) {
                i22 = i21 + 1;
                if (i21 >= 0) {
                    AbstractC6820pM.q();
                    throw null;
                }
                c0950Jd = (C0950Jd) obj4;
                c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.X, r2, r14);
                i23 = r2.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(r2, c2527Yh1);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                if (z8) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (r2.O) {
                    r2.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(r2, C4962iQ.f, c3118bX1B);
                Ve3.g(r2, C4962iQ.e, ab1N2);
                mp4 = C4962iQ.g;
                if (r2.O) {
                    AbstractC6494o8.n(i23, r2, i23, mp4);
                } else {
                    AbstractC6494o8.n(i23, r2, i23, mp4);
                }
                Ve3.g(r2, C4962iQ.d, interfaceC3170bi1C2);
                int i44 = i19;
                C2527Yh1 c2527Yh4 = c2527Yh1;
                DA2.b(AbstractC5868ln2.U(String.valueOf(i22), i44, ' '), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZA2.b(za2, AbstractC8587vx2.v, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), c7639sQ, 0, 0, 65534);
                float f7 = f;
                AbstractC4857i13.a(c7639sQ, d.p(c2527Yh4, f7));
                DA2.c(c0950Jd, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, za2, c7639sQ, 0, 384, 126974);
                C7639sQ c7639sQ4 = c7639sQ;
                z2 = true;
                c7639sQ4.r(true);
                i19 = i44;
                f = f7;
                c2527Yh1 = c2527Yh4;
                i21 = i22;
                r14 = 0;
                r2 = c7639sQ4;
            }
            r2.r(r14);
            r2.b0(987609350);
            if (list.size() > 400) {
                DA2.b(AbstractC1329Mu.g("… (+", list.size() - 400, ")"), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZA2.b(za2, AbstractC8587vx2.l, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), c7639sQ, 0, 0, 65534);
                z3 = true;
                r4 = 0;
            } else {
                r4 = r14;
                z3 = z2;
            }
            AbstractC9355yo2.l(c7639sQ, r4, z3, z3);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new H4(po0, z, i, 3);
        }
    }

    public static final void c(C6333nY0 c6333nY0, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(2135957687);
        c7639sQ.b0(170574351);
        if (!c6333nY0.isEmpty()) {
            c7639sQ.r(false);
            float f = 12;
            float f2 = 8;
            Zg3.a(d.c, null, new C2175Ux1(f, f2, f, f2), false, null, null, null, false, new C6942po0(c6333nY0, interfaceC0139Bi0, 3), c7639sQ, 390, 250);
            BO1 bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C7779sw2(c6333nY0, interfaceC0139Bi0, i, 1);
                return;
            }
            return;
        }
        InterfaceC3170bi1 interfaceC3170bi1M = a.m(d.c, 20);
        MM mmA = KM.a(AbstractC8255ui.e, C8289uq0.a0, c7639sQ, 6);
        int i2 = c7639sQ.P;
        AB1 ab1N = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M);
        InterfaceC5228jQ.g.getClass();
        C4643hD0 c4643hD0 = C4962iQ.b;
        if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        Ve3.g(c7639sQ, C4962iQ.f, mmA);
        Ve3.g(c7639sQ, C4962iQ.e, ab1N);
        MP mp = C4962iQ.g;
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
            AbstractC6494o8.n(i2, c7639sQ, i2, mp);
        }
        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
        DA2.b(AbstractC5952m63.i(R.string.toolsui_term_history_empty, c7639sQ), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZA2.b(AbstractC8587vx2.E, AbstractC8587vx2.e, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), c7639sQ, 0, 0, 65534);
        BO1 bo1G = AbstractC9355yo2.g(c7639sQ, true, false);
        if (bo1G != null) {
            bo1G.d = new C7779sw2(c6333nY0, interfaceC0139Bi0, i, 0);
        }
    }

    public static final void d(int i, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, C7639sQ c7639sQ, int i2) {
        int i3;
        Object obj;
        int i4 = i;
        c7639sQ.d0(-424621582);
        if ((i2 & 14) == 0) {
            i3 = (c7639sQ.e(i4) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= c7639sQ.i(interfaceC0139Bi0) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 7168) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai1) ? 2048 : 1024;
        }
        if ((i3 & 5851) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
            long j = AbstractC8587vx2.b;
            GD0 gd0 = AbstractC5416k63.a;
            InterfaceC3170bi1 interfaceC3170bi1B = androidx.compose.foundation.a.b(interfaceC3170bi1D, j, gd0);
            float f = 12;
            float f2 = 6;
            InterfaceC3170bi1 interfaceC3170bi1N = a.n(interfaceC3170bi1B, f, f2);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
            int i5 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
            InterfaceC5228jQ.g.getClass();
            InterfaceC0035Ai0 interfaceC0035Ai2 = C4962iQ.b;
            boolean z = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(interfaceC0035Ai2);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            DA2.b(AbstractC5952m63.i(R.string.toolsui_term_replay, c7639sQ), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZA2.b(AbstractC8587vx2.D, AbstractC8587vx2.f, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), c7639sQ, 0, 0, 65534);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f));
            c7639sQ.b0(262690324);
            Iterator it = VO0.a.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                obj = C6300nQ.a;
                if (!zHasNext) {
                    break;
                }
                int iIntValue = ((Number) it.next()).intValue();
                boolean z2 = iIntValue == i4;
                String strE = AbstractC0094Ax.e(iIntValue, "x");
                ZA2 za2B = ZA2.b(AbstractC8587vx2.D, z2 ? AbstractC8587vx2.a : AbstractC8587vx2.d, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214);
                boolean z3 = true;
                InterfaceC3170bi1 interfaceC3170bi1B2 = C4401gJ2.b(1, AbstractC8587vx2.c, androidx.compose.foundation.a.b(AbstractC7183qh3.a(a.q(c2527Yh1, 0.0f, 0.0f, f2, 0.0f, 11), RW1.b(f2)), z2 ? AbstractC8587vx2.f : C8427vM.g, gd0), RW1.b(f2));
                c7639sQ.b0(262707129);
                if ((i3 & 112) != 32) {
                    z3 = false;
                }
                boolean zE = c7639sQ.e(
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x01d3: ARITH (r11v22 'zE' boolean) = (wrap boolean:0x01cf: INVOKE (r78v0 'c7639sQ' sQ), (r73v0 int) VIRTUAL call: sQ.e(int):boolean A[MD:(int):boolean (m), WRAPPED]) | (r15v8 'z3' boolean) A[DECLARE_VAR] in method: Y83.d(int, Bi0, Ai0, Ai0, sQ, int):void, file: classes.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:175)
                    	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                    	at java.base/java.util.ArrayList.forEach(Unknown Source)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                    	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                    	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                    	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                    	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                    	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:320)
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r73v0 int
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 866
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.Y83.d(int, Bi0, Ai0, Ai0, sQ, int):void");
            }

            /* JADX WARN: Code duplicated, block: B:100:0x029a  */
            /* JADX WARN: Code duplicated, block: B:102:0x02a1  */
            /* JADX WARN: Code duplicated, block: B:103:0x02a5  */
            /* JADX WARN: Code duplicated, block: B:108:0x02c0  */
            /* JADX WARN: Code duplicated, block: B:111:0x0303  */
            /* JADX WARN: Code duplicated, block: B:113:0x0318  */
            /* JADX WARN: Code duplicated, block: B:115:0x031c  */
            /* JADX WARN: Code duplicated, block: B:121:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:94:0x023b  */
            /* JADX WARN: Code duplicated, block: B:95:0x0245  */
            /* JADX WARN: Code duplicated, block: B:98:0x027a  */
            public static final void e(QO0 qo0, int i, boolean z, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i2) {
                int size;
                MP mp;
                MP mp2;
                Object objQ;
                MP mp3;
                InterfaceC2611Zc1 interfaceC2611Zc1E;
                int i3;
                AB1 ab1N;
                InterfaceC3170bi1 interfaceC3170bi1C;
                BO1 bo1G;
                c7639sQ.d0(-2117202177);
                c7639sQ.b0(215014317);
                Object objQ2 = c7639sQ.Q();
                Object obj = C6300nQ.a;
                if (objQ2 == obj) {
                    objQ2 = R03.d(0);
                    c7639sQ.l0(objQ2);
                }
                C8322uy1 c8322uy1 = (C8322uy1) objQ2;
                c7639sQ.r(false);
                c7639sQ.b0(215015941);
                long j = qo0.a;
                boolean zF = c7639sQ.f(j);
                Object objQ3 = c7639sQ.Q();
                if (zF || objQ3 == obj) {
                    objQ3 = AbstractC6552oM.Q(qo0.d, "\n", null, null, null, 62);
                    c7639sQ.l0(objQ3);
                }
                String str = (String) objQ3;
                c7639sQ.r(false);
                int iH = c8322uy1.h();
                c7639sQ.b0(215018344);
                int i4 = (i2 & 112) ^ 48;
                boolean zE = c7639sQ.e(iH) | c7639sQ.f(j) | ((i4 > 32 && c7639sQ.e(i)) || (i2 & 48) == 32);
                Object objQ4 = c7639sQ.Q();
                if (zE || objQ4 == obj) {
                    objQ4 = R03.d(0);
                    c7639sQ.l0(objQ4);
                }
                C8322uy1 c8322uy2 = (C8322uy1) objQ4;
                c7639sQ.r(false);
                int iH2 = c8322uy1.h();
                c7639sQ.b0(215020840);
                boolean zE2 = c7639sQ.e(iH2) | c7639sQ.f(j) | ((i4 > 32 && c7639sQ.e(i)) || (i2 & 48) == 32);
                Object objQ5 = c7639sQ.Q();
                if (zE2 || objQ5 == obj) {
                    objQ5 = R03.d(0);
                    c7639sQ.l0(objQ5);
                }
                C8322uy1 c8322uy3 = (C8322uy1) objQ5;
                c7639sQ.r(false);
                c7639sQ.b0(215023423);
                boolean zF2 = c7639sQ.f(j) | ((i4 > 32 && c7639sQ.e(i)) || (i2 & 48) == 32);
                Object objQ6 = c7639sQ.Q();
                if (zF2 || objQ6 == obj) {
                    List list = VO0.a;
                    List list2 = qo0.j;
                    ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Long.valueOf(((C6172mw2) it.next()).c));
                    }
                    int i5 = i < 1 ? 1 : i;
                    ArrayList arrayList2 = new ArrayList(arrayList.size());
                    Iterator it2 = arrayList.iterator();
                    long jMax = 0;
                    long j2 = 0;
                    while (it2.hasNext()) {
                        long jLongValue = ((Number) it2.next()).longValue();
                        j2 += AbstractC9316yf3.j(jLongValue - jMax, 0L, 2000L);
                        jMax = Math.max(jMax, jLongValue);
                        arrayList2.add(Long.valueOf(j2 / ((long) i5)));
                    }
                    c7639sQ.l0(arrayList2);
                    objQ6 = arrayList2;
                }
                List list3 = (List) objQ6;
                c7639sQ.r(false);
                A03.g(Long.valueOf(j), Integer.valueOf(i), Integer.valueOf(c8322uy1.h()), new C8315uw2(str, list3, c8322uy2, i, c8322uy3, null), c7639sQ);
                ZA2 za2 = z ? AbstractC8587vx2.B : AbstractC8587vx2.x;
                boolean z2 = c8322uy2.h() >= str.length();
                if (z2) {
                    size = qo0.k.size() + (qo0.l > 0 ? 1 : 0) + c8322uy3.h();
                } else {
                    size = 0;
                }
                int i6 = 1 + size + ((c8322uy3.h() < list3.size() || !z2) ? 0 : 1);
                FillElement fillElement = d.c;
                MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                int i7 = c7639sQ.P;
                AB1 ab1N2 = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, fillElement);
                InterfaceC5228jQ.g.getClass();
                InterfaceC0035Ai0 interfaceC0035Ai1 = C4962iQ.b;
                boolean z3 = c7639sQ.a instanceof InterfaceC5041ii;
                if (!z3) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(interfaceC0035Ai1);
                } else {
                    c7639sQ.o0();
                }
                MP mp4 = C4962iQ.f;
                Ve3.g(c7639sQ, mp4, mmA);
                MP mp5 = C4962iQ.e;
                Ve3.g(c7639sQ, mp5, ab1N2);
                MP mp6 = C4962iQ.g;
                if (!c7639sQ.O) {
                    mp = mp5;
                    if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i7))) {
                    }
                    mp2 = C4962iQ.d;
                    Ve3.g(c7639sQ, mp2, interfaceC3170bi1C2);
                    c7639sQ.b0(614520664);
                    objQ = c7639sQ.Q();
                    if (objQ == obj) {
                        objQ = new C1360Nb2(3, c8322uy1);
                        c7639sQ.l0(objQ);
                    }
                    InterfaceC0035Ai0 interfaceC0035Ai2 = (InterfaceC0035Ai0) objQ;
                    c7639sQ.r(false);
                    int i8 = i2 >> 3;
                    mp3 = mp;
                    d(i, interfaceC0139Bi0, interfaceC0035Ai2, interfaceC0035Ai0, c7639sQ, (i8 & 14) | 384 | ((i2 >> 6) & 112) | (i8 & 7168));
                    if (1.0f > 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                    interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                    i3 = c7639sQ.P;
                    ab1N = c7639sQ.n();
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
                    if (z3) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(interfaceC0035Ai1);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp4, interfaceC2611Zc1E);
                    Ve3.g(c7639sQ, mp3, ab1N);
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                        AbstractC6494o8.n(i3, c7639sQ, i3, mp6);
                    }
                    Ve3.g(c7639sQ, mp2, interfaceC3170bi1C);
                    AbstractC8051tx2.c(AbstractC9492zK0.a(c7639sQ), i6, new C5911ly1(Integer.valueOf(c8322uy3.h()), Integer.valueOf(c8322uy2.h())), new C9119xw2(z2, qo0, list3, za2, c8322uy2, z, c8322uy3), c7639sQ, 0);
                    bo1G = AbstractC9355yo2.g(c7639sQ, true, true);
                    if (bo1G != null) {
                        bo1G.d = new C8643w90(qo0, i, z, interfaceC0139Bi0, interfaceC0035Ai0, i2);
                    }
                }
                mp = mp5;
                AbstractC6494o8.n(i7, c7639sQ, i7, mp6);
                mp2 = C4962iQ.d;
                Ve3.g(c7639sQ, mp2, interfaceC3170bi1C2);
                c7639sQ.b0(614520664);
                objQ = c7639sQ.Q();
                if (objQ == obj) {
                    objQ = new C1360Nb2(3, c8322uy1);
                    c7639sQ.l0(objQ);
                }
                InterfaceC0035Ai0 interfaceC0035Ai3 = (InterfaceC0035Ai0) objQ;
                c7639sQ.r(false);
                int i9 = i2 >> 3;
                mp3 = mp;
                d(i, interfaceC0139Bi0, interfaceC0035Ai3, interfaceC0035Ai0, c7639sQ, (i9 & 14) | 384 | ((i2 >> 6) & 112) | (i9 & 7168));
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                i3 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, layoutWeightElement2);
                if (z3) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(interfaceC0035Ai1);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp4, interfaceC2611Zc1E);
                Ve3.g(c7639sQ, mp3, ab1N);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i3, c7639sQ, i3, mp6);
                } else {
                    AbstractC6494o8.n(i3, c7639sQ, i3, mp6);
                }
                Ve3.g(c7639sQ, mp2, interfaceC3170bi1C);
                AbstractC8051tx2.c(AbstractC9492zK0.a(c7639sQ), i6, new C5911ly1(Integer.valueOf(c8322uy3.h()), Integer.valueOf(c8322uy2.h())), new C9119xw2(z2, qo0, list3, za2, c8322uy2, z, c8322uy3), c7639sQ, 0);
                bo1G = AbstractC9355yo2.g(c7639sQ, true, true);
                if (bo1G != null) {
                    bo1G.d = new C8643w90(qo0, i, z, interfaceC0139Bi0, interfaceC0035Ai0, i2);
                }
            }

            public static final void f(String str, ZA2 za2, C7639sQ c7639sQ, int i) {
                int i2;
                c7639sQ.d0(-906770642);
                if ((i & 14) == 0) {
                    i2 = (c7639sQ.g(str) ? 4 : 2) | i;
                } else {
                    i2 = i;
                }
                if ((i & 112) == 0) {
                    i2 |= c7639sQ.g(za2) ? 32 : 16;
                }
                if ((i2 & 91) == 18 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    DA2.b("# Maya: ".concat(str), a.o(C2527Yh1.b, 0.0f, 4, 1), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZA2.b(za2, AbstractC8587vx2.l, 0L, null, new C1378Ng0(1), null, null, 0L, null, 0, 0L, null, null, 16777206), c7639sQ, 48, 0, 65532);
                }
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C1395Nk1(str, za2, i, 12);
                }
            }

            public static final void g(int i, C7639sQ c7639sQ) {
                String string;
                c7639sQ.d0(-885592872);
                if (i == 0 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
                    c7639sQ.b0(648397896);
                    Object objQ = c7639sQ.Q();
                    C6536oI c6536oI = C6300nQ.a;
                    if (objQ == c6536oI) {
                        HF2 hf2 = EF2.a;
                        objQ = T03.h(EF2.b, H53.Y);
                        c7639sQ.l0(objQ);
                    }
                    InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
                    c7639sQ.r(false);
                    JF2 jf2 = JF2.SERVER;
                    Map mapG = PU0.g(new C5911ly1(jf2, AbstractC5952m63.i(R.string.shell_agents_pick_auto, c7639sQ)), new C5911ly1(JF2.QUICK, AbstractC5952m63.i(R.string.settings_voice_pause_fast, c7639sQ)), new C5911ly1(JF2.CAREFUL, AbstractC5952m63.i(R.string.settings_voice_pause_patient, c7639sQ)), new C5911ly1(JF2.OFF, AbstractC5952m63.i(R.string.settings_voice_awareness_off, c7639sQ)));
                    AbstractC2904ai3.b(0, 2, c7639sQ, null, AbstractC5952m63.i(R.string.settings_voice_pause_title, c7639sQ));
                    List listQ0 = AbstractC6552oM.q0(mapG.keySet());
                    if (mapG.containsKey((JF2) interfaceC6123mk1.getValue())) {
                        jf2 = (JF2) interfaceC6123mk1.getValue();
                    }
                    ZH.i(listQ0, jf2, new C7823t6(mapG, 0), new J3(5, interfaceC6123mk1, context), null, c7639sQ, 8);
                    JF2 jf3 = (JF2) interfaceC6123mk1.getValue();
                    c7639sQ.b0(648425083);
                    boolean zG = c7639sQ.g(jf3);
                    Object objQ2 = c7639sQ.Q();
                    if (zG || objQ2 == c6536oI) {
                        objQ2 = EF2.b();
                        c7639sQ.l0(objQ2);
                    }
                    HF2 hf3 = (HF2) objQ2;
                    c7639sQ.r(false);
                    if (hf3.a) {
                        StringBuilder sbM = AbstractC0094Ax.m("p ≥ ", String.format(Locale.ROOT, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(Math.max(hf3.b, C8938xF2.O.c().a))}, 1)), " · ", hf3.c);
                        sbM.append(" ms");
                        string = sbM.toString();
                    } else {
                        string = "–";
                    }
                    ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    C4506gi.a.a();
                    DA2.b(string, a.q(C2527Yh1.b, 0.0f, 6, 0.0f, 0.0f, 13), C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 48, 0, 65528);
                }
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C7524s(i, 6);
                }
            }

            public static String h(C3223bv1 c3223bv1) {
                StringBuilder sb = new StringBuilder(128);
                sb.append("{\"ts\":");
                sb.append(j(c3223bv1.a));
                sb.append(",\"kind\":");
                sb.append(i(c3223bv1.b));
                String str = c3223bv1.c;
                if (str.length() > 0) {
                    sb.append(",\"tag\":");
                    sb.append(i(str));
                }
                Boolean bool = c3223bv1.d;
                if (bool != null) {
                    boolean zBooleanValue = bool.booleanValue();
                    sb.append(",\"ok\":");
                    sb.append(zBooleanValue);
                }
                Long l = c3223bv1.e;
                if (l != null) {
                    long jLongValue = l.longValue();
                    sb.append(",\"dur_ms\":");
                    sb.append(jLongValue);
                }
                Map map = c3223bv1.f;
                boolean z = true;
                if (!map.isEmpty()) {
                    sb.append(",\"data\":{");
                    for (Map.Entry entry : map.entrySet()) {
                        String str2 = (String) entry.getKey();
                        String str3 = (String) entry.getValue();
                        if (!z) {
                            sb.append(',');
                        }
                        sb.append(i(str2));
                        sb.append(':');
                        sb.append(i(str3));
                        z = false;
                    }
                    sb.append('}');
                }
                sb.append('}');
                return sb.toString();
            }

            public static String i(String str) {
                if (str == null) {
                    return "\"\"";
                }
                StringBuilder sb = new StringBuilder(str.length() + 8);
                sb.append('\"');
                for (int i = 0; i < str.length(); i++) {
                    char cCharAt = str.charAt(i);
                    if (cCharAt == '\"') {
                        sb.append("\\\"");
                    } else if (cCharAt == '\\') {
                        sb.append("\\\\");
                    } else if (cCharAt == '\n') {
                        sb.append("\\n");
                    } else if (cCharAt == '\r') {
                        sb.append("\\r");
                    } else if (cCharAt == '\t') {
                        sb.append("\\t");
                    } else if (AbstractC2894ag3.c(cCharAt, 32) < 0) {
                        sb.append("\\u");
                        sb.append(String.format(Locale.ROOT, "%04x", Arrays.copyOf(new Object[]{Integer.valueOf(cCharAt)}, 1)));
                    } else {
                        sb.append(cCharAt);
                    }
                }
                sb.append('\"');
                return sb.toString();
            }

            public static String j(long j) {
                long j2 = 1000;
                long j3 = j / j2;
                int i = (int) (j % j2);
                if (i <= 0) {
                    return String.valueOf(j3);
                }
                return j3 + "." + AbstractC5868ln2.v0(AbstractC5868ln2.U(String.valueOf(i), 3, '0'), '0');
            }
        }
