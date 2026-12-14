package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.getmaya.android.R;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: q92, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7038q92 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7038q92(int i, Object obj, Object obj2) {
        super(0);
        this.P = i;
        this.R = obj;
        this.Q = obj2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() throws IOException {
        Object nu1;
        long j;
        HA2 ha2D;
        C3875eM0 c3875eM0;
        C0729Gz2 c0729Gz2;
        C0950Jd c0950Jd;
        C0729Gz2 c0729Gz3;
        Q50 q50;
        C0950Jd c0950Jd2 = null;
        switch (this.P) {
            case 0:
                ((InterfaceC6123mk1) this.Q).setValue(Collections.singletonList((Y82) this.R));
                return UG2.a;
            case 1:
                ((InterfaceC6123mk1) this.Q).setValue((List) this.R);
                return UG2.a;
            case 2:
                C2175Ux1 c2175Ux1 = AbstractC1984Tb2.a;
                ((InterfaceC6123mk1) this.Q).setValue((C1980Ta2) this.R);
                return UG2.a;
            case 3:
                Object obj = UG2.a;
                Context context = (Context) this.R;
                try {
                    context.startActivity(Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", ((C3671db2) this.Q).b), AbstractC8765wc3.h(context, R.string.toolsui_sites_share_link, new Object[0])).addFlags(268435456));
                    nu1 = obj;
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (!(true ^ (nu1 instanceof NU1))) {
                    AbstractC1984Tb2.g(context, AbstractC8765wc3.h(context, R.string.toolsui_sites_no_share, new Object[0]));
                }
                return obj;
            case 4:
                return ((InterfaceC0139Bi0) this.R).k((MayaAccessibilityService) this.Q);
            case 5:
                return new C3383cX((String) this.R, ((C4522gl2) this.Q).l);
            case 6:
                ((InterfaceC6123mk1) this.Q).setValue((C0265Cn2) this.R);
                return UG2.a;
            case 7:
                Context context2 = ((C1852Ru2) this.R).a;
                Uri uri = ((D42) this.Q).a;
                String scheme = uri.getScheme();
                if (scheme != null && scheme.hashCode() == 3143036 && scheme.equals("file")) {
                    return new FileInputStream(new File(uri.getPath()));
                }
                InputStream inputStreamOpenInputStream = context2.getContentResolver().openInputStream(uri);
                if (inputStreamOpenInputStream != null) {
                    return inputStreamOpenInputStream;
                }
                throw new IOException("no stream");
            case 8:
                ((InterfaceC0139Bi0) this.R).k(Long.valueOf(((QO0) this.Q).a));
                return UG2.a;
            case 9:
                long j2 = ((C3568dC0) ((InterfaceC6123mk1) this.Q).getValue()).a;
                C4901iA2 c4901iA2 = (C4901iA2) this.R;
                C1935Sp1 c1935Sp1I = c4901iA2.i();
                long jA = 9205357640488583168L;
                if (c1935Sp1I != null) {
                    C3875eM0 c3875eM1 = c4901iA2.d;
                    if (c3875eM1 != null && (c0729Gz3 = c3875eM1.a) != null) {
                        c0950Jd2 = c0729Gz3.a;
                    }
                    if (c0950Jd2 != null && c0950Jd2.O.length() != 0) {
                        EnumC5338jp0 enumC5338jp0 = (EnumC5338jp0) c4901iA2.p.getValue();
                        int i = enumC5338jp0 == null ? -1 : AbstractC5703lA2.a[enumC5338jp0.ordinal()];
                        if (i != -1) {
                            if (i == 1 || i == 2) {
                                long j3 = c4901iA2.l().b;
                                int i2 = SA2.c;
                                j = j3 >> 32;
                            } else {
                                if (i != 3) {
                                    throw new C6288nN();
                                }
                                long j4 = c4901iA2.l().b;
                                int i3 = SA2.c;
                                j = j4 & 4294967295L;
                            }
                            int i4 = (int) j;
                            C3875eM0 c3875eM2 = c4901iA2.d;
                            if (c3875eM2 != null && (ha2D = c3875eM2.d()) != null && (c3875eM0 = c4901iA2.d) != null && (c0729Gz2 = c3875eM0.a) != null && (c0950Jd = c0729Gz2.a) != null) {
                                int i5 = AbstractC9316yf3.i(c4901iA2.b.d(i4), 0, c0950Jd.O.length());
                                float fE = C1935Sp1.e(ha2D.d(c1935Sp1I.a));
                                GA2 ga2 = ha2D.a;
                                int iF = ga2.f(i5);
                                float fG = ga2.g(iF);
                                float fH = ga2.h(iF);
                                float fH2 = AbstractC9316yf3.h(fE, Math.min(fG, fH), Math.max(fG, fH));
                                if (C3568dC0.a(j2, 0L) || Math.abs(fE - fH2) <= ((int) (j2 >> 32)) / 2) {
                                    C7994tj1 c7994tj1 = ga2.b;
                                    float fD = c7994tj1.d(iF);
                                    jA = R73.a(fH2, ((c7994tj1.b(iF) - fD) / 2) + fD);
                                }
                            }
                        }
                    }
                }
                return new C1935Sp1(jA);
            case 10:
                C9126xy1 c9126xy1 = AbstractC7282r5.a;
                AbstractC7282r5.b((Context) this.R, (EnumC2025Tm) this.Q);
                return UG2.a;
            case 11:
                C4506gi c4506gi = C4506gi.a;
                C9126xy1 c9126xy2 = C4506gi.b;
                F91 f91 = (F91) this.Q;
                c9126xy2.setValue(f91);
                C4506gi.f((Context) this.R, "palette", f91.a);
                return UG2.a;
            case 12:
                C4506gi c4506gi2 = C4506gi.a;
                C9126xy1 c9126xy3 = C4506gi.c;
                EnumC4319g11 enumC4319g11 = (EnumC4319g11) this.Q;
                c9126xy3.setValue(enumC4319g11);
                C4506gi.f((Context) this.R, "font", enumC4319g11.O);
                return UG2.a;
            case TYPE_UINT32_VALUE:
                C4506gi c4506gi3 = C4506gi.a;
                C9126xy1 c9126xy4 = C4506gi.d;
                EnumC7691sc1 enumC7691sc1 = (EnumC7691sc1) this.Q;
                c9126xy4.setValue(enumC7691sc1);
                C4506gi.f((Context) this.R, "text_scale", enumC7691sc1.O);
                return UG2.a;
            case TYPE_ENUM_VALUE:
                C4506gi c4506gi4 = C4506gi.a;
                C9126xy1 c9126xy5 = C4506gi.f;
                EnumC7423rc1 enumC7423rc1 = (EnumC7423rc1) this.Q;
                c9126xy5.setValue(enumC7423rc1);
                C4506gi.f((Context) this.R, "surface_style", enumC7423rc1.O);
                return UG2.a;
            case TYPE_SFIXED32_VALUE:
                C4506gi c4506gi5 = C4506gi.a;
                C9126xy1 c9126xy6 = C4506gi.e;
                EnumC3516d11 enumC3516d11 = (EnumC3516d11) this.Q;
                c9126xy6.setValue(enumC3516d11);
                C4506gi.f((Context) this.R, "corners", enumC3516d11.O);
                return UG2.a;
            case 16:
                ((C6783pC2) this.R).getClass();
                return new C5443kC2(C6783pC2.d((List) this.Q));
            case TYPE_SINT32_VALUE:
                FD2 fd2 = (FD2) this.R;
                fd2.getClass();
                synchronized (FD2.d) {
                    q50 = Q50.O;
                    fd2.k(q50);
                }
                ((InterfaceC6123mk1) this.Q).setValue(q50);
                return UG2.a;
            case TYPE_SINT64_VALUE:
                ((C8682wI2) this.R).i();
                ((InterfaceC0035Ai0) this.Q).a();
                return UG2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ((InterfaceC0139Bi0) this.R).k(((C8177uQ1) this.Q).e);
                return UG2.a;
            case 20:
                ((U9) ((InterfaceC6268nI) this.R)).b(new C0950Jd(6, ((C8177uQ1) this.Q).e, null));
                return UG2.a;
            case 21:
                ((InterfaceC0139Bi0) this.R).k(((MK2) this.Q).d);
                return UG2.a;
            case 22:
                ((InterfaceC0139Bi0) this.R).k((EnumC4104fC1) this.Q);
                return UG2.a;
            case 23:
                C5499kQ2 c5499kQ2H = C3626dQ2.a.h((Context) this.R, false, QL2.R);
                C3626dQ2.b.i(null);
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("WAKE health hint dismissed cause=" + ((EnumC4161fQ2) this.Q).O + " n=" + c5499kQ2H.v);
                return UG2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                ((InterfaceC6123mk1) this.Q).setValue((C9529zT1) this.R);
                return UG2.a;
            case 25:
                ((InterfaceC6123mk1) this.Q).setValue((CL1) this.R);
                return UG2.a;
            case 26:
                ((InterfaceC6123mk1) this.Q).setValue((JJ2) this.R);
                return UG2.a;
            default:
                GD0 gd0 = MayaForegroundService.T5;
                String str = ((C2837aU0) this.Q).b;
                Context context3 = (Context) this.R;
                GD0.G(context3, new Intent(context3, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.PLAY_MACRO").putExtra("extra_text", str));
                return UG2.a;
        }
    }
}
