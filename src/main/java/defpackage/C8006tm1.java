package defpackage;

import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.media.AudioRecord;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.draw.ShadowGraphicsLayerElement;
import androidx.security.crypto.MasterKey;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: tm1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8006tm1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8006tm1(AbstractC8274um1 abstractC8274um1, C4793hm1 c4793hm1) {
        super(1);
        this.P = 0;
        this.Q = abstractC8274um1;
    }

    /* JADX WARN: Code duplicated, block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0273  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        C5911ly1 c5911ly1;
        int i = 9;
        boolean z = true;
        int i2 = 0;
        switch (this.P) {
            case 0:
                C1192Ll1 c1192Ll1 = (C1192Ll1) obj;
                AbstractC2439Xl1 abstractC2439Xl1 = c1192Ll1.P;
                if (!(abstractC2439Xl1 instanceof AbstractC2439Xl1)) {
                    abstractC2439Xl1 = null;
                }
                if (abstractC2439Xl1 == null) {
                    return null;
                }
                c1192Ll1.g();
                AbstractC8274um1 abstractC8274um1 = (AbstractC8274um1) this.Q;
                AbstractC2439Xl1 abstractC2439Xl1C = abstractC8274um1.c(abstractC2439Xl1);
                if (abstractC2439Xl1C == null) {
                    return null;
                }
                if (abstractC2439Xl1C.equals(abstractC2439Xl1)) {
                    return c1192Ll1;
                }
                C1503Ol1 c1503Ol1B = abstractC8274um1.b();
                Bundle bundleE = abstractC2439Xl1C.e(c1192Ll1.g());
                C3454cm1 c3454cm1 = c1503Ol1B.h;
                return C6718oz0.i(c3454cm1.a, abstractC2439Xl1C, bundleE, c3454cm1.g(), c3454cm1.p);
            case 1:
                return ((ResolveInfo) obj).loadLabel((PackageManager) this.Q).toString();
            case 2:
                return ((CG2) this.Q).a(new Object[0], ((H52) obj).c);
            case 3:
                List list = ((DP0) ((EP0) this.Q)).a;
                int size = list.size();
                ArrayList arrayList = (ArrayList) list;
                ((C6009mK0) obj).j(size, null, new ZW0(i, arrayList), new JN(new C4557gu1(i2, arrayList), true, -632812321));
                return UG2.a;
            case 4:
                AudioRecord audioRecord = (AudioRecord) ((C0924Iw1) obj).a.get();
                if (audioRecord != null && audioRecord != ((AudioRecord) this.Q)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 5:
                KA1 ka1 = (KA1) obj;
                C0208Bz1 c0208Bz1 = (C0208Bz1) this.Q;
                return KA1.a(ka1, 0L, null, null, 8, ka1.d, null, "", c0208Bz1.a, c0208Bz1.b, c0208Bz1.c, null, 0L, false, false, false, false, 8372351);
            case 6:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                C5434kA1 c5434kA1 = (C5434kA1) this.Q;
                if (zBooleanValue) {
                    c5434kA1.getClass();
                    return C5124j2.f.l(c5434kA1.a).o();
                }
                c5434kA1.getClass();
                return C5124j2.f.l(c5434kA1.a).h().getString("access", null);
            case 7:
                UK2 uk2 = (UK2) this.Q;
                ViewParent parent = uk2.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(uk2);
                }
                return uk2;
            case 8:
                int iIntValue = ((Number) obj).intValue();
                List list2 = KH1.a;
                C9005xW1 c9005xW1 = (C9005xW1) ((Qg3) this.Q);
                return KH1.p("room.dispute", iIntValue, new C5911ly1("room", c9005xW1.a), new C5911ly1("seq", Integer.valueOf(c9005xW1.b)));
            case 9:
                int iIntValue2 = ((Number) obj).intValue();
                List list3 = KH1.a;
                E00 e00 = (E00) this.Q;
                return KH1.p("dm.read", iIntValue2, new C5911ly1("from", e00.a), new C5911ly1("seq", Long.valueOf(e00.e)));
            case 10:
                int iIntValue3 = ((Number) obj).intValue();
                List list4 = KH1.a;
                return KH1.p("profile.set", iIntValue3, new C5911ly1("name", ((OH1) ((AbstractC5016ic3) this.Q)).a));
            case 11:
                MotionEvent motionEvent = (MotionEvent) obj;
                InterfaceC0139Bi0 interfaceC0139Bi0 = ((DJ1) this.Q).b;
                (interfaceC0139Bi0 != null ? interfaceC0139Bi0 : null).k(motionEvent);
                return UG2.a;
            case 12:
                String str = (String) obj;
                C5911ly1[] c5911ly1Arr = (C5911ly1[]) this.Q;
                int length = c5911ly1Arr.length;
                while (i2 < length) {
                    c5911ly1 = c5911ly1Arr[i2];
                    if (AbstractC2894ag3.b(c5911ly1.O, str)) {
                        if (c5911ly1 != null) {
                            return (String) c5911ly1.P;
                        }
                        return null;
                    }
                    i2++;
                }
                c5911ly1 = null;
                if (c5911ly1 != null) {
                    return (String) c5911ly1.P;
                }
                return null;
            case TYPE_UINT32_VALUE:
                Throwable th = (Throwable) obj;
                CancellationException cancellationException = new CancellationException("Recomposer effect job completed");
                cancellationException.initCause(th);
                HO1 ho1 = (HO1) this.Q;
                synchronized (ho1.b) {
                    try {
                        SD0 sd0 = ho1.c;
                        if (sd0 != null) {
                            C2544Yl2 c2544Yl2 = ho1.r;
                            CO1 co1 = CO1.P;
                            c2544Yl2.getClass();
                            c2544Yl2.j(null, co1);
                            C2544Yl2 c2544Yl3 = HO1.v;
                            sd0.g(cancellationException);
                            ho1.o = null;
                            sd0.U(new C5891lt1(i, ho1, th));
                        } else {
                            ho1.d = cancellationException;
                            C2544Yl2 c2544Yl4 = ho1.r;
                            CO1 co2 = CO1.O;
                            c2544Yl4.getClass();
                            c2544Yl4.j(null, co2);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return UG2.a;
            case TYPE_ENUM_VALUE:
                ((C8979xQ) this.Q).z(obj);
                return UG2.a;
            case TYPE_SFIXED32_VALUE:
                ((InputConnectionC2818aP1) this.Q).a((InterfaceC9154y40) obj);
                return UG2.a;
            case 16:
                return Boolean.valueOf(AbstractC2894ag3.b(((C9529zT1) obj).a, ((C9529zT1) this.Q).a));
            case TYPE_SINT32_VALUE:
                ((DU1) this.Q).getClass();
                return Boolean.valueOf(DU1.c((String) obj) != null);
            case TYPE_SINT64_VALUE:
                LX1 lx1 = ((JX1) this.Q).c;
                return Boolean.valueOf(lx1 != null ? lx1.b(obj) : true);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return Boolean.valueOf(((C6869pY0) obj).b().O < ((Number) ((C5911ly1) this.Q).P).intValue());
            case 20:
                float fFloatValue = ((Number) obj).floatValue();
                X02 x02 = (X02) this.Q;
                float fH = x02.a.h() + fFloatValue + x02.e;
                float fH2 = AbstractC9316yf3.h(fH, 0.0f, x02.d.h());
                int i3 = (fH == fH2 ? 1 : 0) ^ 1;
                C8322uy1 c8322uy1 = x02.a;
                float fH3 = fH2 - c8322uy1.h();
                int iRound = Math.round(fH3);
                c8322uy1.i(c8322uy1.h() + iRound);
                x02.e = fH3 - iRound;
                if (i3 != 0) {
                    fFloatValue = fH3;
                }
                return Float.valueOf(fFloatValue);
            case 21:
                ((C6194n12) this.Q).s0.g0 = (InterfaceC7876tI0) obj;
                return UG2.a;
            case 22:
                long j = ((C1935Sp1) obj).a;
                C9141y12 c9141y12 = (C9141y12) this.Q;
                return new C1935Sp1(C9141y12.a(c9141y12, c9141y12.h, j, c9141y12.g));
            case 23:
                String str2 = (String) obj;
                List<C4593h22> listA = Eh3.a(str2, (C5597kn) this.Q);
                if (listA.isEmpty()) {
                    return str2;
                }
                StringBuilder sb = new StringBuilder(str2.length());
                for (C4593h22 c4593h22 : listA) {
                    sb.append((CharSequence) str2, i2, c4593h22.a);
                    sb.append(c4593h22.c);
                    i2 = c4593h22.b;
                }
                sb.append((CharSequence) str2, i2, str2.length());
                return sb.toString();
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                AbstractC8084u42.g((C5137j42) obj, ((C6058mW1) this.Q).a);
                return UG2.a;
            case 25:
                ((C9424z42) this.Q).c();
                return UG2.a;
            case 26:
                QU1 qu1 = (QU1) obj;
                ShadowGraphicsLayerElement shadowGraphicsLayerElement = (ShadowGraphicsLayerElement) this.Q;
                qu1.m(qu1.a() * shadowGraphicsLayerElement.b);
                qu1.o(shadowGraphicsLayerElement.c);
                qu1.e(shadowGraphicsLayerElement.d);
                qu1.c(shadowGraphicsLayerElement.e);
                qu1.r(shadowGraphicsLayerElement.f);
                return UG2.a;
            case 27:
                ((Number) obj).floatValue();
                return Float.valueOf(((GY) this.Q).C(56));
            case 28:
                QU1 qu2 = (QU1) obj;
                C0733Ha2 c0733Ha2 = (C0733Ha2) this.Q;
                qu2.i(c0733Ha2.b0);
                qu2.l(c0733Ha2.c0);
                qu2.b(c0733Ha2.d0);
                qu2.t(c0733Ha2.e0);
                qu2.v(c0733Ha2.f0);
                qu2.m(c0733Ha2.g0);
                float f = c0733Ha2.h0;
                if (qu2.X != f) {
                    qu2.O |= MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                    qu2.X = f;
                }
                float f2 = c0733Ha2.i0;
                if (qu2.Y != f2) {
                    qu2.O |= 512;
                    qu2.Y = f2;
                }
                qu2.h(c0733Ha2.j0);
                float f3 = c0733Ha2.k0;
                if (qu2.a0 != f3) {
                    qu2.O |= 2048;
                    qu2.a0 = f3;
                }
                qu2.s(c0733Ha2.l0);
                qu2.o(c0733Ha2.m0);
                qu2.e(c0733Ha2.n0);
                qu2.g(c0733Ha2.o0);
                qu2.c(c0733Ha2.p0);
                qu2.r(c0733Ha2.q0);
                qu2.f(c0733Ha2.r0);
                return UG2.a;
            default:
                return Boolean.valueOf(AbstractC8011tn2.n(((C5286jd2) obj).a, ((C5286jd2) this.Q).a));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8006tm1(Object obj, int i) {
        super(1);
        this.P = i;
        this.Q = obj;
    }
}
