package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import com.getmaya.android.MayaApplication;
import com.getmaya.android.ui.UnlockActivity;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.shaded.protobuf.Reader;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class QA0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ QA0(Object obj, int i) {
        super(0);
        this.P = i;
        this.Q = obj;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v7, types: [NF0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r9v22, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r9v23, types: [java.lang.Object[]] */
    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        interfaceC7876tI0 = null;
        InterfaceC7876tI0 interfaceC7876tI0 = null;
        int i = 0;
        z = false;
        boolean z = false;
        int i2 = 0;
        z = false;
        boolean z2 = false;
        switch (this.P) {
            case 0:
                return (InputMethodManager) ((View) ((C7398rW2) this.Q).P).getContext().getSystemService("input_method");
            case 1:
                return (InputMethodManager) ((View) ((RA0) this.Q).P).getContext().getSystemService("input_method");
            case 2:
                return Float.valueOf(((C7963td0) this.Q).a);
            case 3:
                OI0 oi0 = ((HI0) this.Q).l0;
                oi0.r.k0 = true;
                MI0 mi0 = oi0.s;
                if (mi0 != null) {
                    mi0.h0 = true;
                }
                return UG2.a;
            case 4:
                NI0 ni0 = (NI0) this.Q;
                OI0 oi1 = ni0.v0;
                oi1.k = 0;
                C8266uk1 c8266uk1V = oi1.a.v();
                int i3 = c8266uk1V.Q;
                if (i3 > 0) {
                    Object[] objArr = c8266uk1V.O;
                    int i4 = 0;
                    do {
                        NI0 ni1 = ((HI0) objArr[i4]).l0.r;
                        ni1.U = ni1.V;
                        ni1.V = Reader.READ_DONE;
                        ni1.h0 = false;
                        if (ni1.Y == 2) {
                            ni1.Y = 3;
                        }
                        i4++;
                    } while (i4 < i3);
                }
                OI0 oi2 = ni0.v0;
                C8266uk1 c8266uk1V2 = oi2.a.v();
                int i5 = c8266uk1V2.Q;
                if (i5 > 0) {
                    Object[] objArr2 = c8266uk1V2.O;
                    int i6 = 0;
                    do {
                        ((HI0) objArr2[i6]).l0.r.i0.d = false;
                        i6++;
                    } while (i6 < i5);
                }
                ni0.m().I0().d();
                HI0 hi0 = oi2.a;
                C8266uk1 c8266uk1V3 = hi0.v();
                int i7 = c8266uk1V3.Q;
                if (i7 > 0) {
                    Object[] objArr3 = c8266uk1V3.O;
                    int i8 = 0;
                    do {
                        HI0 hi1 = (HI0) objArr3[i8];
                        if (hi1.l0.r.U != hi1.t()) {
                            hi0.L();
                            hi0.y();
                            if (hi1.t() == Integer.MAX_VALUE) {
                                hi1.l0.r.E0();
                            }
                        }
                        i8++;
                    } while (i8 < i7);
                }
                C8266uk1 c8266uk1V4 = hi0.v();
                int i9 = c8266uk1V4.Q;
                if (i9 > 0) {
                    Object[] objArr4 = c8266uk1V4.O;
                    do {
                        II0 ii0 = ((HI0) objArr4[i]).l0.r.i0;
                        ii0.e = ii0.d;
                        i++;
                    } while (i < i9);
                }
                return UG2.a;
            case 5:
                OI0 oi3 = (OI0) this.Q;
                oi3.a().b(oi3.t);
                return UG2.a;
            case 6:
                return new BK0((LX1) this.Q, R50.O);
            case 7:
                return new BaseInputConnection(((C4143fM0) this.Q).O, false);
            case 8:
                C5731lH2 c5731lH2 = UnlockActivity.P;
                EnumC8410vH2 enumC8410vH2C = C5731lH2.c(((XQ0) this.Q).a);
                if (enumC8410vH2C != null && enumC8410vH2C.a()) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 9:
                C0939Ja0 c0939Ja0 = C0939Ja0.a;
                String str = ((EnumC0523Fa0) this.Q).O;
                synchronized (c0939Ja0) {
                    C0939Ja0.e(Long.MAX_VALUE, str);
                }
                return UG2.a;
            case 10:
                Activity activity = (Activity) this.Q;
                if (activity != null) {
                    activity.moveTaskToBack(true);
                }
                return UG2.a;
            case 11:
                MayaApplication mayaApplication = (MayaApplication) this.Q;
                try {
                    long jNanoTime = System.nanoTime();
                    boolean zV = WM0.w.v(mayaApplication).v();
                    File file = AbstractC3806e6.a;
                    AbstractC3806e6.c("TOOLS cached ok=" + zV + " ms=" + ((System.nanoTime() - jNanoTime) / ((long) 1000000)));
                    break;
                } catch (Throwable unused) {
                }
                return UG2.a;
            case 12:
                return ((D91) this.Q).a.getSharedPreferences("maya_overlay", 0);
            case TYPE_UINT32_VALUE:
                Set set = AbstractC2752a90.a;
                X7 x7M = C0675Gm0.M(C0675Gm0.Q, (C4084f8) this.Q, "deepseek-flash", 3, false, 0, false, 0L, C6724p01.p0, 120);
                S7 s7J = X7.j(x7M, AbstractC2752a90.a(), null, null, 200, false, null, Z80.Q, 48);
                DR0 dr0C = AbstractC7832t73.c(s7J);
                T7 t7B = AbstractC2752a90.b(x7M.b, dr0C);
                Boolean boolValueOf = dr0C instanceof C9520zR0 ? null : Boolean.valueOf(t7B.a);
                R7 r7 = s7J instanceof R7 ? (R7) s7J : null;
                String str2 = r7 != null ? r7.d : null;
                if (str2 == null) {
                    str2 = "";
                }
                return new Y80(boolValueOf, str2, t7B.b);
            case TYPE_ENUM_VALUE:
                ((C9021xa1) this.Q).r();
                return UG2.a;
            case TYPE_SFIXED32_VALUE:
                if (!((C2195Vc1) this.Q).y) {
                    ((C2195Vc1) this.Q).y = true;
                    AbstractC3806e6.c("WALLPAPER first frame");
                }
                return UG2.a;
            case 16:
                C3705di1 c3705di1 = (C3705di1) this.Q;
                c3705di1.f = false;
                HashSet hashSet = new HashSet();
                C8266uk1 c8266uk1 = c3705di1.d;
                int i10 = c8266uk1.Q;
                C8266uk1 c8266uk2 = c3705di1.e;
                if (i10 > 0) {
                    Object[] objArr5 = c8266uk1.O;
                    int i11 = 0;
                    do {
                        HI0 hi2 = (HI0) objArr5[i11];
                        HM1 hm1 = (HM1) c8266uk2.O[i11];
                        AbstractC2902ai1 abstractC2902ai1 = (AbstractC2902ai1) hi2.k0.f;
                        if (abstractC2902ai1.a0) {
                            C3705di1.b(abstractC2902ai1, hm1, hashSet);
                        }
                        i11++;
                    } while (i11 < i10);
                }
                c8266uk1.h();
                c8266uk2.h();
                C8266uk1 c8266uk3 = c3705di1.b;
                int i12 = c8266uk3.Q;
                C8266uk1 c8266uk4 = c3705di1.c;
                if (i12 > 0) {
                    Object[] objArr6 = c8266uk3.O;
                    do {
                        C1617Po c1617Po = (C1617Po) objArr6[i2];
                        HM1 hm2 = (HM1) c8266uk4.O[i2];
                        if (c1617Po.a0) {
                            C3705di1.b(c1617Po, hm2, hashSet);
                        }
                        i2++;
                    } while (i2 < i12);
                }
                c8266uk3.h();
                c8266uk4.h();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((C1617Po) it.next()).S0();
                }
                return UG2.a;
            case TYPE_SINT32_VALUE:
                C1192Ll1 c1192Ll1 = (C1192Ll1) this.Q;
                Context context = c1192Ll1.O;
                Context applicationContext = context != null ? context.getApplicationContext() : null;
                return new ZX1(applicationContext instanceof Application ? (Application) applicationContext : null, c1192Ll1, c1192Ll1.g());
            case TYPE_SINT64_VALUE:
                return ((C1923Sm1) this.Q).c;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return ((C2235Vm1) this.Q).Q0();
            case 20:
                AbstractC0472En1 abstractC0472En1 = ((AbstractC0472En1) this.Q).c0;
                if (abstractC0472En1 != null) {
                    abstractC0472En1.f1();
                }
                return UG2.a;
            case 21:
                C9354yo1 c9354yo1 = (C9354yo1) this.Q;
                synchronized (c9354yo1.d) {
                    ArrayList arrayList = new ArrayList();
                    c9354yo1.f(arrayList);
                    c9354yo1.e(arrayList);
                }
                return UG2.a;
            case 22:
                return U73.b(((C5970mA1) this.Q).a, "GET", "/files/limits", null, null, null, 28);
            case 23:
                return Float.valueOf(((KA1) this.Q).b() / 100.0f);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C4904iB1 c4904iB1 = (C4904iB1) this.Q;
                C4249fk1 c4249fk1 = new C4249fk1(c4904iB1.a.size());
                List list = c4904iB1.a;
                int size = list.size();
                for (int i13 = 0; i13 < size; i13++) {
                    ?? K = (NF0) list.get(i13);
                    Object obj = K.b;
                    int i14 = K.a;
                    Object c6789pE0 = obj != null ? new C6789pE0(Integer.valueOf(i14), K.b) : Integer.valueOf(i14);
                    int iD = c4249fk1.d(c6789pE0);
                    ?? r11 = iD < 0;
                    Object obj2 = r11 != false ? null : c4249fk1.c[iD];
                    if (obj2 != null) {
                        if (!(obj2 instanceof List) || ((obj2 instanceof TE0) && !(obj2 instanceof VE0))) {
                            K = AbstractC6820pM.k(obj2, K);
                        } else {
                            List listB = ZF2.b(obj2);
                            listB.add(K);
                            K = listB;
                        }
                    }
                    if (r11 == true) {
                        int i15 = ~iD;
                        c4249fk1.b[i15] = c6789pE0;
                        c4249fk1.c[i15] = K;
                    } else {
                        c4249fk1.c[iD] = K;
                    }
                }
                return new C4517gk1(c4249fk1);
            case 25:
                C5732lI c5732lI = (C5732lI) this.Q;
                c5732lI.j = false;
                c5732lI.k = false;
                c5732lI.o = true;
                return UG2.a;
            case 26:
                return Boolean.valueOf(C3271c6.d((C3271c6) this.Q) != null);
            case 27:
                String strD = UH0.d(UH0.a, 0L, 3);
                if (strD == null) {
                    strD = UH0.g(3, 0L);
                }
                ArrayList arrayListB = UH0.b(2, 30000L);
                EnumC0714Gw enumC0714GwC = AbstractC4053f13.c(strD);
                EnumC0714Gw enumC0714Gw = EnumC0714Gw.Q;
                if (enumC0714GwC != enumC0714Gw) {
                    return enumC0714GwC;
                }
                boolean zIsEmpty = arrayListB.isEmpty();
                EnumC0714Gw enumC0714Gw2 = EnumC0714Gw.P;
                if (!zIsEmpty) {
                    Iterator it2 = arrayListB.iterator();
                    while (it2.hasNext()) {
                        if (AbstractC4053f13.c((String) it2.next()) == enumC0714Gw2) {
                        }
                    }
                    if (!AbstractC2894ag3.b((Boolean) this.Q, Boolean.FALSE)) {
                        return enumC0714Gw;
                    }
                } else if (!AbstractC2894ag3.b((Boolean) this.Q, Boolean.FALSE)) {
                    return enumC0714Gw;
                }
                return enumC0714Gw2;
            case 28:
                C5567kg0 c5567kg0 = (C5567kg0) ((InterfaceC5835lg0) this.Q);
                int i16 = c5567kg0.c;
                return Float.valueOf(i16 > 0 ? c5567kg0.b / i16 : 0.0f);
            default:
                HJ1 hj1 = (HJ1) this.Q;
                InterfaceC7876tI0 parentLayoutCoordinates = hj1.getParentLayoutCoordinates();
                if (parentLayoutCoordinates != null && parentLayoutCoordinates.J()) {
                    interfaceC7876tI0 = parentLayoutCoordinates;
                }
                if (interfaceC7876tI0 != null && hj1.m0getPopupContentSizebOM6tXw() != null) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
