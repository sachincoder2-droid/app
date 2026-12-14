package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;
import android.view.Surface;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import com.getmaya.android.wallpaper.MayaWallpaperService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class Lf3 {
    public static final C2765aC0 a(long j, long j2) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return new C2765aC0(i, i2, ((int) (j2 >> 32)) + i, ((int) (j2 & 4294967295L)) + i2);
    }

    public static final void b(int i, C7639sQ c7639sQ) {
        UQ2 uq2;
        C1833Rq c1833Rq;
        float f;
        C2527Yh1 c2527Yh1;
        String str;
        float f2;
        Integer num;
        C7639sQ c7639sQ2;
        UQ2 uq3;
        Integer numValueOf;
        c7639sQ.d0(1896197007);
        if (i == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            InterfaceC6289nN0 interfaceC6289nN0 = (InterfaceC6289nN0) c7639sQ.l(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ).O;
            c7639sQ.b0(1449190514);
            Object objQ2 = c7639sQ.Q();
            H53 h53 = H53.Y;
            if (objQ2 == c6536oI) {
                objQ2 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objQ2);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ2;
            Object objI = AbstractC9355yo2.i(1449192146, c7639sQ, false);
            if (objI == c6536oI) {
                objI = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(1449193804, c7639sQ, false);
            if (objI2 == c6536oI) {
                objI2 = T03.h(null, h53);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI2;
            Object objI3 = AbstractC9355yo2.i(1449196530, c7639sQ, false);
            if (objI3 == c6536oI) {
                objI3 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI3);
            }
            InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI3;
            Object objI4 = AbstractC9355yo2.i(1449203569, c7639sQ, false);
            if (objI4 == c6536oI) {
                objI4 = R03.d(0);
                c7639sQ.l0(objI4);
            }
            C8322uy1 c8322uy1 = (C8322uy1) objI4;
            c7639sQ.r(false);
            A03.a(interfaceC6289nN0, new C4585h1(interfaceC6289nN0, c8322uy1, 4), c7639sQ);
            A03.f(Integer.valueOf(c8322uy1.h()), Integer.valueOf(((Number) T03.b(MayaWallpaperService.Q, c7639sQ).getValue()).intValue()), new WQ2(null, interfaceC6123mk2, interfaceC6123mk1, context), c7639sQ);
            C1833Rq c1833Rq2 = new C1833Rq(22, interfaceC6123mk4, context);
            boolean zBooleanValue = ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
            boolean zBooleanValue2 = ((Boolean) interfaceC6123mk2.getValue()).booleanValue();
            QQ2 qq2 = (QQ2) interfaceC6123mk3.getValue();
            boolean zBooleanValue3 = ((Boolean) interfaceC6123mk4.getValue()).booleanValue();
            if (zBooleanValue2) {
                uq2 = new UQ2(true, true, zBooleanValue3 ? "This phone's wallpaper screen would not open from here. Use your phone's own Settings to change the wallpaper." : null, zBooleanValue3, !zBooleanValue3);
            } else {
                if (zBooleanValue) {
                    if ((qq2 != null ? VQ2.a[qq2.ordinal()] : -1) == 1) {
                        uq2 = new UQ2(true, false, zBooleanValue3 ? "This phone did not let Maya take her wallpaper off, and its wallpaper screen would not open from here. Change the wallpaper in your phone's own Settings." : "This phone did not let Maya take her wallpaper off. Choose any other wallpaper and hers goes.", true, !zBooleanValue3);
                    } else {
                        uq2 = new UQ2(true, false, null, false, false);
                    }
                } else {
                    int i2 = qq2 == null ? -1 : VQ2.a[qq2.ordinal()];
                    if (i2 == -1) {
                        uq2 = new UQ2(false, false, null, false, false);
                    } else if (i2 == 1) {
                        uq2 = new UQ2(false, false, "Maya is no longer your wallpaper.", false, false);
                    } else if (i2 == 2) {
                        uq2 = new UQ2(false, false, zBooleanValue3 ? "Removed. Maya is no longer your wallpaper. To pick a new one, use your phone's own Settings." : "Removed. Maya is no longer your wallpaper.", false, !zBooleanValue3);
                    } else {
                        if (i2 != 3) {
                            throw new C6288nN();
                        }
                        uq2 = new UQ2(false, false, "Maya is not your wallpaper right now, so there is nothing to remove.", false, false);
                    }
                }
            }
            UQ2 uq4 = uq2;
            boolean z = uq4.e;
            String str2 = uq4.c;
            boolean z2 = uq4.a;
            if ((z2 || str2 != null || z) ? false : true) {
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C6233n91(i, 24);
                    return;
                }
                return;
            }
            C2527Yh1 c2527Yh2 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh2, 1.0f);
            float f3 = AbstractC7156qc1.c;
            float f4 = AbstractC7156qc1.b;
            InterfaceC3170bi1 interfaceC3170bi1Q = a.q(interfaceC3170bi1D, 0.0f, f3, 0.0f, f4, 5);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1Q);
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            c7639sQ.b0(-1880311770);
            if (z2) {
                String strI = AbstractC5952m63.i(R.string.settings_core_wallpaper_note, c7639sQ);
                ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                C4506gi c4506gi = C4506gi.a;
                c4506gi.a();
                c1833Rq = c1833Rq2;
                str = str2;
                num = null;
                DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
                c2527Yh1 = c2527Yh2;
                f = f4;
                c7639sQ2 = c7639sQ;
                AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f));
                uq3 = uq4;
                boolean z3 = uq3.b;
                String strI2 = AbstractC5952m63.i(z3 ? R.string.settings_core_wallpaper_button_busy : R.string.settings_core_wallpaper_button, c7639sQ2);
                C1509On c1509On = new C1509On((C3639dU) wu, interfaceC6123mk2, interfaceC6123mk4, context, interfaceC6289nN0, c1833Rq, interfaceC6123mk1, interfaceC6123mk3, c8322uy1);
                f2 = 1.0f;
                c4506gi.a();
                AbstractC3248c11.c(strI2, c1509On, d.d(c2527Yh1, 1.0f), AbstractC6726p03.B(), !z3, C4506gi.c().o, c7639sQ, 384, 0);
            } else {
                c1833Rq = c1833Rq2;
                f = f4;
                c2527Yh1 = c2527Yh2;
                str = str2;
                f2 = 1.0f;
                num = null;
                c7639sQ2 = c7639sQ;
                uq3 = uq4;
            }
            c7639sQ2.r(false);
            c7639sQ2.b0(-1880241773);
            String strI3 = str;
            if (strI3 != null) {
                c7639sQ2.b0(-1880241083);
                if (z2) {
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f));
                }
                c7639sQ2.r(false);
                c7639sQ2.b0(-2032684368);
                switch (strI3) {
                    case "This phone did not let Maya take her wallpaper off. Choose any other wallpaper and hers goes.":
                        numValueOf = Integer.valueOf(R.string.settings_core_wallpaper_line_refused);
                        break;
                    case "Maya is no longer your wallpaper.":
                        numValueOf = Integer.valueOf(R.string.settings_core_wallpaper_line_gone_since);
                        break;
                    case "Removed. Maya is no longer your wallpaper. To pick a new one, use your phone's own Settings.":
                        numValueOf = Integer.valueOf(R.string.settings_core_wallpaper_line_removed_no_picker);
                        break;
                    case "This phone did not let Maya take her wallpaper off, and its wallpaper screen would not open from here. Change the wallpaper in your phone's own Settings.":
                        numValueOf = Integer.valueOf(R.string.settings_core_wallpaper_line_refused_no_picker);
                        break;
                    case "Removed. Maya is no longer your wallpaper.":
                        numValueOf = Integer.valueOf(R.string.settings_core_wallpaper_line_removed);
                        break;
                    case "This phone's wallpaper screen would not open from here. Use your phone's own Settings to change the wallpaper.":
                        numValueOf = Integer.valueOf(R.string.settings_core_wallpaper_line_no_picker);
                        break;
                    case "Maya is not your wallpaper right now, so there is nothing to remove.":
                        numValueOf = Integer.valueOf(R.string.settings_core_wallpaper_line_nothing);
                        break;
                    default:
                        numValueOf = num;
                        break;
                }
                if (numValueOf != null) {
                    strI3 = AbstractC5952m63.i(numValueOf.intValue(), c7639sQ2);
                }
                c7639sQ2.r(false);
                AbstractC2904ai3.a(strI3, null, uq3.d ? EnumC4567gx.P : EnumC4567gx.O, c7639sQ, 0, 2);
            }
            c7639sQ2.r(false);
            c7639sQ2.b0(-1880235072);
            if (z) {
                AbstractC3248c11.c(PU1.d(c2527Yh1, f, c7639sQ2, R.string.settings_core_wallpaper_picker, c7639sQ2), c1833Rq, d.d(c2527Yh1, f2), AbstractC6726p03.a0(), false, 0L, c7639sQ, 384, 48);
            }
            c7639sQ2.r(false);
            c7639sQ2.r(true);
        }
        BO1 bo1V2 = c7639sQ.v();
        if (bo1V2 != null) {
            bo1V2.d = new C6233n91(i, 25);
        }
    }

    public static void c(CaptureRequest.Builder builder, C7239qv1 c7239qv1) {
        C7239qv1 c7239qv1E = C7239qv1.e(C7575sA.d(c7239qv1).b);
        for (C0358Dl c0358Dl : c7239qv1E.f()) {
            CaptureRequest.Key key = (CaptureRequest.Key) c0358Dl.c;
            try {
                builder.set(key, c7239qv1E.h(c0358Dl));
            } catch (IllegalArgumentException unused) {
                Objects.toString(key);
            }
        }
    }

    public static CaptureRequest d(C6504oA c6504oA, CameraDevice cameraDevice, Map map) {
        InterfaceC5909ly interfaceC5909ly;
        if (cameraDevice == null) {
            return null;
        }
        List listUnmodifiableList = Collections.unmodifiableList(c6504oA.a);
        ArrayList arrayList = new ArrayList();
        Iterator it = listUnmodifiableList.iterator();
        while (it.hasNext()) {
            Surface surface = (Surface) map.get((SX) it.next());
            if (surface == null) {
                throw new IllegalArgumentException("DeferrableSurface not in configuredSurfaceMap");
            }
            arrayList.add(surface);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        int i = c6504oA.c;
        CaptureRequest.Builder builderA = (i == 5 && (interfaceC5909ly = c6504oA.h) != null && (interfaceC5909ly.q() instanceof TotalCaptureResult)) ? AbstractC2381Wx.a(cameraDevice, (TotalCaptureResult) interfaceC5909ly.q()) : cameraDevice.createCaptureRequest(i);
        LQ lq = c6504oA.b;
        c(builderA, (C7239qv1) lq);
        C7239qv1 c7239qv1E = C7239qv1.e(C7575sA.d(lq).b);
        CaptureRequest.Key key = CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE;
        if (!c7239qv1E.a(C3500cy.N(key))) {
            C0358Dl c0358Dl = C6504oA.k;
            Range range = C8540vm.e;
            Range range2 = (Range) lq.d(c0358Dl, range);
            Objects.requireNonNull(range2);
            if (!range2.equals(range)) {
                Range range3 = (Range) lq.d(c0358Dl, range);
                Objects.requireNonNull(range3);
                builderA.set(key, range3);
            }
        }
        C0358Dl c0358Dl2 = C6504oA.i;
        if (lq.a(c0358Dl2)) {
            builderA.set(CaptureRequest.JPEG_ORIENTATION, (Integer) lq.h(c0358Dl2));
        }
        C0358Dl c0358Dl3 = C6504oA.j;
        if (lq.a(c0358Dl3)) {
            builderA.set(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) lq.h(c0358Dl3)).byteValue()));
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            builderA.addTarget((Surface) it2.next());
        }
        builderA.setTag(c6504oA.g);
        return builderA.build();
    }

    public static final C2765aC0 e(C6298nP1 c6298nP1) {
        return new C2765aC0(Math.round(c6298nP1.a), Math.round(c6298nP1.b), Math.round(c6298nP1.c), Math.round(c6298nP1.d));
    }

    public static final Rect f(C2765aC0 c2765aC0) {
        return new Rect(c2765aC0.a, c2765aC0.b, c2765aC0.c, c2765aC0.d);
    }

    public static final Rect g(C6298nP1 c6298nP1) {
        return new Rect((int) c6298nP1.a, (int) c6298nP1.b, (int) c6298nP1.c, (int) c6298nP1.d);
    }

    public static final RectF h(C6298nP1 c6298nP1) {
        return new RectF(c6298nP1.a, c6298nP1.b, c6298nP1.c, c6298nP1.d);
    }

    public static final C6298nP1 i(Rect rect) {
        return new C6298nP1(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static final C6298nP1 j(RectF rectF) {
        return new C6298nP1(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }
}
