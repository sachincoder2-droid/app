package defpackage;

import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.getmaya.android.core.MayaForegroundService;
import com.getmaya.android.ui.browser.BrowserActivity;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.File;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

/* JADX INFO: renamed from: h3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4595h3 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4595h3(C7639sQ c7639sQ, C7855tD c7855tD, C2404Xc2 c2404Xc2, AbstractC3442cj1 abstractC3442cj1) {
        super(0);
        this.P = 14;
        this.Q = c7639sQ;
        this.R = c7855tD;
        this.S = c2404Xc2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        UG2 ug2;
        InterfaceC0141Bi2 interfaceC0141Bi2;
        int i = 0;
        switch (this.P) {
            case 0:
                ((InterfaceC0035Ai0) this.Q).a();
                if (((EnumC8612w3) this.R) == EnumC8612w3.P) {
                    ((InterfaceC0139Bi0) this.S).k(EnumC8344v3.P);
                }
                return UG2.a;
            case 1:
                try {
                    SecretKey secretKeyA = C4888i8.a((C4888i8) this.Q);
                    if (secretKeyA == null) {
                        return null;
                    }
                    Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                    cipher.init(1, secretKeyA);
                    cipher.updateAAD((byte[]) this.R);
                    byte[] bArrDoFinal = cipher.doFinal(((String) this.S).getBytes(SD.a));
                    byte[] iv = cipher.getIV();
                    if (iv != null && iv.length == 12) {
                        return Base64.encodeToString(AbstractC0450Ei.I(iv, bArrDoFinal), 2);
                    }
                    return null;
                } catch (Exception unused) {
                    return null;
                }
            case 2:
                C8322uy1 c8322uy1 = (C8322uy1) this.R;
                if (c8322uy1.h() <= 1 || ((Boolean) ((InterfaceC6123mk1) this.S).getValue()).booleanValue()) {
                    ((InterfaceC0035Ai0) this.Q).a();
                } else {
                    AbstractC6494o8.o(-1, c8322uy1);
                }
                return UG2.a;
            case 3:
                InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.S;
                EnumC1809Rk enumC1809Rk = (EnumC1809Rk) interfaceC6123mk1.getValue();
                EnumC1809Rk enumC1809Rk2 = (EnumC1809Rk) this.Q;
                if (enumC1809Rk != enumC1809Rk2) {
                    interfaceC6123mk1.setValue(enumC1809Rk2);
                    ((C2017Tk) this.R).a.edit().putString("volume", enumC1809Rk2.O).apply();
                }
                return UG2.a;
            case 4:
                C2017Tk c2017Tk = (C2017Tk) this.Q;
                c2017Tk.a.edit().remove("log").apply();
                ((InterfaceC6123mk1) this.R).setValue(c2017Tk.i());
                c2017Tk.m();
                ((InterfaceC6123mk1) this.S).setValue(Integer.valueOf(c2017Tk.a.getInt("total_today", 0)));
                return UG2.a;
            case 5:
                E92 e92 = ((C7744so) this.R).e0;
                JI0 ji0 = (JI0) this.S;
                ((C5766lQ1) this.Q).O = e92.n(ji0.O.d(), ji0.getLayoutDirection(), ji0);
                return UG2.a;
            case 6:
                C1010Js c1010Js = (C1010Js) this.R;
                C6298nP1 c6298nP1Q0 = C1010Js.Q0(c1010Js, (InterfaceC7876tI0) this.S, (InterfaceC0035Ai0) this.Q);
                if (c6298nP1Q0 == null) {
                    return null;
                }
                WS ws = c1010Js.b0;
                if (!C3568dC0.a(ws.j0, 0L)) {
                    return c6298nP1Q0.l(ws.U0(c6298nP1Q0, ws.j0) ^ (-9223372034707292160L));
                }
                throw new IllegalStateException("Expected BringIntoViewRequester to not be used before parents are placed.".toString());
            case 7:
                Set set = BrowserActivity.q0;
                Boolean bool = Boolean.FALSE;
                ((InterfaceC6123mk1) this.R).setValue(bool);
                ((InterfaceC6123mk1) this.S).setValue(bool);
                InterfaceC0141Bi2 interfaceC0141Bi3 = (InterfaceC0141Bi2) this.Q;
                if (interfaceC0141Bi3 != null) {
                    ((C7671sY) interfaceC0141Bi3).a();
                }
                return UG2.a;
            case 8:
                Set set2 = BrowserActivity.q0;
                ((BrowserActivity) this.R).x((C3747dt) this.S);
                ((InterfaceC0035Ai0) this.Q).a();
                return UG2.a;
            case 9:
                Kg3 kg3 = ((C4106fD) this.Q).b;
                List listB = (List) this.R;
                if (kg3 != null) {
                    listB = kg3.b((String) this.S, listB);
                }
                ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listB, 10));
                Iterator it = listB.iterator();
                while (it.hasNext()) {
                    arrayList.add((X509Certificate) ((Certificate) it.next()));
                }
                return arrayList;
            case 10:
                ((InterfaceC6123mk1) this.R).setValue((C5244jU) this.Q);
                ((InterfaceC6123mk1) this.S).setValue(Boolean.FALSE);
                return UG2.a;
            case 11:
                InterfaceC2232Vl2 interfaceC2232Vl2 = (InterfaceC2232Vl2) this.Q;
                if (((PE) interfaceC2232Vl2.getValue()).b || ((PE) interfaceC2232Vl2.getValue()).o != null) {
                    AbstractC5307jh3.q(1, (C8322uy1) this.R);
                } else {
                    ((InterfaceC6123mk1) this.S).setValue(Boolean.TRUE);
                }
                return UG2.a;
            case 12:
                C5468kJ c5468kJ = (C5468kJ) this.Q;
                String str = ((C3064bK) ((InterfaceC6123mk1) this.R).getValue()).a;
                c5468kJ.getClass();
                try {
                    C7191qj1 c7191qj1 = C5468kJ.d;
                    C7191qj1.o(c5468kJ.a, str).delete();
                    break;
                } catch (Throwable unused2) {
                }
                C5468kJ.f++;
                ((C8322uy1) this.S).i(((C8322uy1) this.S).h() + 1);
                return UG2.a;
            case TYPE_UINT32_VALUE:
                C3064bK c3064bK = (C3064bK) ((InterfaceC6123mk1) this.S).getValue();
                C5468kJ c5468kJ2 = (C5468kJ) this.Q;
                InterfaceC0555Fi0 interfaceC0555Fi0 = c5468kJ2.c;
                if (interfaceC0555Fi0 != null) {
                    String str2 = c3064bK.a;
                    String str3 = (String) this.R;
                    interfaceC0555Fi0.j(str2, str3);
                    C5468kJ.d.y(c5468kJ2.a, str2, AbstractC6079mb1.e("Theek hai - build shuru kar di: \"", AbstractC5868ln2.p0(120, str3), "\". Live tab dekho."));
                }
                return UG2.a;
            case TYPE_ENUM_VALUE:
                C7639sQ c7639sQ = (C7639sQ) this.Q;
                C6568oQ c6568oQ = c7639sQ.L;
                C7855tD c7855tD = (C7855tD) this.R;
                C2404Xc2 c2404Xc2 = (C2404Xc2) this.S;
                C7855tD c7855tD2 = c6568oQ.b;
                try {
                    c6568oQ.b = c7855tD;
                    C2404Xc2 c2404Xc3 = c7639sQ.F;
                    int[] iArr = c7639sQ.n;
                    LW1 lw1 = c7639sQ.u;
                    c7639sQ.n = null;
                    c7639sQ.u = null;
                    try {
                        c7639sQ.F = c2404Xc2;
                        boolean z = c6568oQ.e;
                        try {
                            c6568oQ.e = false;
                            throw null;
                        } catch (Throwable th) {
                            c6568oQ.e = z;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        c7639sQ.F = c2404Xc3;
                        c7639sQ.n = iArr;
                        c7639sQ.u = lw1;
                        throw th2;
                    }
                } catch (Throwable th3) {
                    c6568oQ.b = c7855tD2;
                    throw th3;
                }
            case TYPE_SFIXED32_VALUE:
                String str4 = ((C8715wR) this.S).a;
                ((C8179uR) this.R).a.f(str4);
                File file = AbstractC3806e6.a;
                AbstractC0094Ax.v("CONNECTOR ", str4, " disconnected");
                ((InterfaceC0035Ai0) this.Q).a();
                return UG2.a;
            case 16:
                WS ws2 = (WS) this.Q;
                C0282Cs c0282Cs = ws2.f0;
                while (true) {
                    boolean zM = c0282Cs.a.m();
                    ug2 = UG2.a;
                    if (zM) {
                        C8266uk1 c8266uk1 = c0282Cs.a;
                        if (c8266uk1.l()) {
                            throw new NoSuchElementException("MutableVector is empty.");
                        }
                        C6298nP1 c6298nP1 = (C6298nP1) ((TS) c8266uk1.O[c8266uk1.Q - 1]).a.a();
                        if (c6298nP1 == null ? true : ws2.S0(c6298nP1, ws2.j0)) {
                            ((TS) c8266uk1.o(c8266uk1.Q - 1)).b.l(ug2);
                        }
                    }
                }
                if (ws2.i0) {
                    C6298nP1 c6298nP1R0 = ws2.R0();
                    if (c6298nP1R0 != null && ws2.S0(c6298nP1R0, ws2.j0)) {
                        ws2.i0 = false;
                    }
                }
                ((C3326cI2) this.R).e = WS.Q0(ws2, (InterfaceC1425Ns) this.S);
                return ug2;
            case TYPE_SINT32_VALUE:
                ((InterfaceC0035Ai0) this.Q).a();
                if (AbstractC2894ag3.b((String) this.R, "PrimaryEditable") && (interfaceC0141Bi2 = (InterfaceC0141Bi2) this.S) != null) {
                    ((C7671sY) interfaceC0141Bi2).b();
                }
                return Boolean.TRUE;
            case TYPE_SINT64_VALUE:
                C0835Ia0 c0835Ia0 = (C0835Ia0) this.Q;
                EnumC0523Fa0 enumC0523Fa0 = (EnumC0523Fa0) this.R;
                c0835Ia0.a.edit().putBoolean("lock_" + enumC0523Fa0.O, true).apply();
                C0939Ja0 c0939Ja0 = C0939Ja0.a;
                String str5 = enumC0523Fa0.O;
                synchronized (c0939Ja0) {
                    C0939Ja0.e(Long.MAX_VALUE, str5);
                }
                synchronized (c0939Ja0) {
                    C0939Ja0.e(Long.MAX_VALUE, "settings");
                }
                C8322uy1 c8322uy2 = (C8322uy1) this.S;
                F73.c(c8322uy2.h() + 1, c8322uy2);
                return UG2.a;
            case com.google.crypto.tink.subtle.Base64.Encoder.LINE_GROUPS /* 19 */:
                C0835Ia0 c0835Ia1 = (C0835Ia0) this.Q;
                AbstractC6494o8.p(c0835Ia1.a, "app_lock_on", true);
                synchronized (C0939Ja0.a) {
                    C0939Ja0.e(Long.MAX_VALUE, "settings");
                }
                C8322uy1 c8322uy3 = (C8322uy1) this.R;
                F73.c(c8322uy3.h() + 1, c8322uy3);
                if (c0835Ia1.a().isEmpty()) {
                    ((InterfaceC6123mk1) this.S).setValue(Boolean.TRUE);
                }
                return UG2.a;
            case 20:
                try {
                    ((Context) this.R).startActivity(Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", (String) this.Q), (String) this.S).addFlags(268435456));
                    break;
                } catch (Throwable unused3) {
                }
                return UG2.a;
            case 21:
                MI0 mi0 = (MI0) this.Q;
                OI0 oi0 = mi0.m0;
                oi0.j = 0;
                C8266uk1 c8266uk1V = oi0.a.v();
                int i2 = c8266uk1V.Q;
                if (i2 > 0) {
                    Object[] objArr = c8266uk1V.O;
                    int i3 = 0;
                    do {
                        MI0 mi1 = ((HI0) objArr[i3]).l0.s;
                        mi1.U = mi1.V;
                        mi1.V = Reader.READ_DONE;
                        if (mi1.W == 2) {
                            mi1.W = 3;
                        }
                        i3++;
                    } while (i3 < i2);
                }
                OI0 oi1 = mi0.m0;
                C8266uk1 c8266uk1V2 = oi1.a.v();
                int i4 = c8266uk1V2.Q;
                if (i4 > 0) {
                    Object[] objArr2 = c8266uk1V2.O;
                    int i5 = 0;
                    do {
                        ((HI0) objArr2[i5]).l0.s.f0.d = false;
                        i5++;
                    } while (i5 < i4);
                }
                HR0 hr0 = mi0.m().A0;
                OI0 oi2 = (OI0) this.S;
                if (hr0 != null) {
                    boolean z2 = hr0.V;
                    List listN = oi2.a.n();
                    int size = listN.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        HR0 hr0X0 = ((AbstractC0472En1) ((HI0) listN.get(i6)).k0.d).X0();
                        if (hr0X0 != null) {
                            hr0X0.V = z2;
                        }
                    }
                }
                ((HR0) this.R).I0().d();
                if (mi0.m().A0 != null) {
                    List listN2 = oi2.a.n();
                    int size2 = listN2.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        HR0 hr0X1 = ((AbstractC0472En1) ((HI0) listN2.get(i7)).k0.d).X0();
                        if (hr0X1 != null) {
                            hr0X1.V = false;
                        }
                    }
                }
                HI0 hi0 = oi1.a;
                C8266uk1 c8266uk1V3 = hi0.v();
                int i8 = c8266uk1V3.Q;
                if (i8 > 0) {
                    Object[] objArr3 = c8266uk1V3.O;
                    int i9 = 0;
                    do {
                        MI0 mi2 = ((HI0) objArr3[i9]).l0.s;
                        int i10 = mi2.U;
                        int i11 = mi2.V;
                        if (i10 != i11 && i11 == Integer.MAX_VALUE) {
                            mi2.x0();
                        }
                        i9++;
                    } while (i9 < i8);
                }
                C8266uk1 c8266uk1V4 = hi0.v();
                int i12 = c8266uk1V4.Q;
                if (i12 > 0) {
                    Object[] objArr4 = c8266uk1V4.O;
                    do {
                        II0 ii0 = ((HI0) objArr4[i]).l0.s.f0;
                        ii0.e = ii0.d;
                        i++;
                    } while (i < i12);
                }
                return UG2.a;
            case 22:
                C6009mK0 c6009mK0 = (C6009mK0) ((InterfaceC2232Vl2) this.Q).getValue();
                C9224yK0 c9224yK0 = (C9224yK0) this.R;
                return new C6277nK0(c9224yK0, c6009mK0, (GJ0) this.S, new C0991Jn0((ZB0) c9224yK0.d.f.getValue(), c6009mK0));
            case 23:
                GD0 gd0 = MayaForegroundService.T5;
                GD0.E((Context) this.R, AbstractC3708dj.j(((JK0) this.S).c, " ke liye follow-up message likho"));
                ((InterfaceC0035Ai0) this.Q).a();
                return UG2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                Boolean bool2 = Boolean.TRUE;
                InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) this.R;
                interfaceC6123mk2.setValue(bool2);
                AbstractC5030if3.f((WU) this.Q, null, 0, new C7356rM0((WM0) this.S, interfaceC6123mk2, null), 3);
                return UG2.a;
            case 25:
                C3971ei0 c3971ei0 = (C3971ei0) this.R;
                String str6 = c3971ei0.a;
                C3166bh2 c3166bh2 = (C3166bh2) this.Q;
                Object obj = c3166bh2.get(str6);
                Boolean bool3 = Boolean.TRUE;
                if (!AbstractC2894ag3.b(obj, bool3)) {
                    c3166bh2.put(c3971ei0.a, bool3);
                    ((InterfaceC0139Bi0) this.S).k(c3971ei0);
                }
                return UG2.a;
            case 26:
                AbstractC5030if3.f((WU) this.Q, null, 0, new MP0((C5730lH1) this.R, (ED0) this.S, null), 3);
                return UG2.a;
            case 27:
                ((InterfaceC0555Fi0) this.Q).j(Integer.valueOf(((C8322uy1) this.S).h()), (ZR0) this.R);
                return UG2.a;
            case 28:
                ((InterfaceC6123mk1) this.R).setValue((String) this.Q);
                ((InterfaceC6123mk1) this.S).setValue(null);
                return UG2.a;
            default:
                AbstractC5030if3.f((WU) this.Q, null, 0, new QW0((C9644zu) this.R, (C5625ku) this.S, null), 3);
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4595h3(EU eu, InterfaceC0141Bi2 interfaceC0141Bi2) {
        super(0);
        this.P = 17;
        this.Q = eu;
        this.R = "PrimaryNotEditable";
        this.S = interfaceC0141Bi2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4595h3(Object obj, Object obj2, InterfaceC0035Ai0 interfaceC0035Ai0, int i) {
        super(0);
        this.P = i;
        this.R = obj;
        this.S = obj2;
        this.Q = interfaceC0035Ai0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4595h3(Object obj, Object obj2, Object obj3, int i) {
        super(0);
        this.P = i;
        this.Q = obj;
        this.R = obj2;
        this.S = obj3;
    }
}
