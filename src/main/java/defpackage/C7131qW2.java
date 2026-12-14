package defpackage;

import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CaptureResult;
import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.util.Size;
import android.view.Surface;
import androidx.work.impl.WorkDatabase;
import java.nio.BufferUnderflowException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: qW2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7131qW2 implements InterfaceC8015to2, InterfaceC5909ly, InterfaceC1906Si0, InterfaceC4442gU {
    public final /* synthetic */ int O;
    public final Object P;
    public final Object Q;

    public /* synthetic */ C7131qW2(int i, Object obj, Object obj2) {
        this.O = i;
        this.P = obj;
        this.Q = obj2;
    }

    @Override // defpackage.InterfaceC5909ly
    public void a(C6495o80 c6495o80) {
        String strValueOf;
        super.a(c6495o80);
        CaptureResult.Key key = CaptureResult.SCALER_CROP_REGION;
        CaptureResult captureResult = (CaptureResult) this.Q;
        Rect rect = (Rect) captureResult.get(key);
        ArrayList arrayList = c6495o80.a;
        if (rect != null) {
            c6495o80.c("ImageWidth", String.valueOf(rect.width()), arrayList);
            c6495o80.c("ImageLength", String.valueOf(rect.height()), arrayList);
        }
        try {
            Integer num = (Integer) captureResult.get(CaptureResult.JPEG_ORIENTATION);
            if (num != null) {
                c6495o80.d(num.intValue());
            }
        } catch (BufferUnderflowException unused) {
        }
        Long l = (Long) captureResult.get(CaptureResult.SENSOR_EXPOSURE_TIME);
        if (l != null) {
            c6495o80.c("ExposureTime", String.valueOf(l.longValue() / TimeUnit.SECONDS.toNanos(1L)), arrayList);
        }
        Float f = (Float) captureResult.get(CaptureResult.LENS_APERTURE);
        if (f != null) {
            c6495o80.c("FNumber", String.valueOf(f.floatValue()), arrayList);
        }
        Integer numValueOf = (Integer) captureResult.get(CaptureResult.SENSOR_SENSITIVITY);
        if (numValueOf != null) {
            Integer num2 = (Integer) captureResult.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST);
            if (num2 != null) {
                numValueOf = Integer.valueOf(numValueOf.intValue() * ((int) (num2.intValue() / 100.0f)));
            }
            int iIntValue = numValueOf.intValue();
            c6495o80.c("SensitivityType", String.valueOf(3), arrayList);
            c6495o80.c("PhotographicSensitivity", String.valueOf(Math.min(65535, iIntValue)), arrayList);
        }
        Float f2 = (Float) captureResult.get(CaptureResult.LENS_FOCAL_LENGTH);
        if (f2 != null) {
            c6495o80.c("FocalLength", AbstractC1329Mu.f((long) (f2.floatValue() * 1000.0f), "/1000"), arrayList);
        }
        Integer num3 = (Integer) captureResult.get(CaptureResult.CONTROL_AWB_MODE);
        if (num3 != null) {
            int iC = AbstractC0094Ax.C(num3.intValue() == 0 ? 2 : 1);
            if (iC != 0) {
                strValueOf = iC != 1 ? null : String.valueOf(1);
            } else {
                strValueOf = String.valueOf(0);
            }
            c6495o80.c("WhiteBalance", strValueOf, arrayList);
        }
    }

    public void b(HI0 hi0, boolean z) {
        C7416rb c7416rb = (C7416rb) this.Q;
        C7416rb c7416rb2 = (C7416rb) this.P;
        if (z) {
            c7416rb2.i(hi0);
            c7416rb.i(hi0);
        } else {
            if (c7416rb2.o(hi0)) {
                return;
            }
            c7416rb.i(hi0);
        }
    }

    @Override // defpackage.InterfaceC5909ly
    public C2464Xr2 c() {
        return (C2464Xr2) this.P;
    }

    @Override // defpackage.InterfaceC5909ly
    public long d() {
        Long l = (Long) ((CaptureResult) this.Q).get(CaptureResult.SENSOR_TIMESTAMP);
        if (l == null) {
            return -1L;
        }
        return l.longValue();
    }

    @Override // defpackage.InterfaceC1906Si0
    public void e(Object obj) {
        switch (this.O) {
            case 6:
                ((C7824t60) this.Q).j.n.remove((Y50) this.P);
                break;
            case 10:
                ((Surface) this.P).release();
                ((SurfaceTexture) this.Q).release();
                break;
            case 12:
                ((C3229bx) this.P).b((C1038Jz) this.Q);
                break;
            case TYPE_ENUM_VALUE:
                break;
            default:
                ((C2944as2) this.Q).P.q();
                break;
        }
    }

    public Size[] f(Size[] sizeArr, int i) {
        List listEmptyList;
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList(Arrays.asList(sizeArr));
        if (((V80) this.P) != null) {
            Size[] sizeArr2 = (i == 34 && "motorola".equalsIgnoreCase(Build.BRAND) && "moto e5 play".equalsIgnoreCase(Build.MODEL)) ? new Size[]{new Size(1920, 1080), new Size(1440, 1080), new Size(1280, 720), new Size(960, 720), new Size(864, 480), new Size(720, 480)} : new Size[0];
            if (sizeArr2.length > 0) {
                arrayList2.addAll(Arrays.asList(sizeArr2));
            }
        }
        C7957tc c7957tc = (C7957tc) this.Q;
        c7957tc.getClass();
        if (((C3817e80) DZ.a.d(C3817e80.class)) == null) {
            listEmptyList = new ArrayList();
        } else {
            String str = Build.BRAND;
            boolean z = "OnePlus".equalsIgnoreCase(str) && "OnePlus6".equalsIgnoreCase(Build.DEVICE);
            String str2 = c7957tc.O;
            if (z) {
                arrayList = new ArrayList();
                if (str2.equals("0") && i == 256) {
                    arrayList.add(new Size(4160, 3120));
                    arrayList.add(new Size(4000, 3000));
                }
            } else if ("OnePlus".equalsIgnoreCase(str) && "OnePlus6T".equalsIgnoreCase(Build.DEVICE)) {
                arrayList = new ArrayList();
                if (str2.equals("0") && i == 256) {
                    arrayList.add(new Size(4160, 3120));
                    arrayList.add(new Size(4000, 3000));
                }
            } else {
                if ("HUAWEI".equalsIgnoreCase(str) && "HWANE".equalsIgnoreCase(Build.DEVICE)) {
                    ArrayList arrayList3 = new ArrayList();
                    if (str2.equals("0") && (i == 34 || i == 35)) {
                        arrayList3.add(new Size(720, 720));
                        arrayList3.add(new Size(400, 400));
                    }
                    listEmptyList = arrayList3;
                } else if (C3817e80.d()) {
                    arrayList = new ArrayList();
                    if (str2.equals("0")) {
                        if (i == 34) {
                            arrayList.add(new Size(4128, 3096));
                            arrayList.add(new Size(4128, 2322));
                            arrayList.add(new Size(3088, 3088));
                            arrayList.add(new Size(3264, 2448));
                            arrayList.add(new Size(3264, 1836));
                            arrayList.add(new Size(2048, 1536));
                            arrayList.add(new Size(2048, 1152));
                            arrayList.add(new Size(1920, 1080));
                        } else if (i == 35) {
                            arrayList.add(new Size(4128, 2322));
                            arrayList.add(new Size(3088, 3088));
                            arrayList.add(new Size(3264, 2448));
                            arrayList.add(new Size(3264, 1836));
                            arrayList.add(new Size(2048, 1536));
                            arrayList.add(new Size(2048, 1152));
                            arrayList.add(new Size(1920, 1080));
                        }
                    } else if (str2.equals("1") && (i == 34 || i == 35)) {
                        arrayList.add(new Size(3264, 2448));
                        arrayList.add(new Size(3264, 1836));
                        arrayList.add(new Size(2448, 2448));
                        arrayList.add(new Size(1920, 1920));
                        arrayList.add(new Size(2048, 1536));
                        arrayList.add(new Size(2048, 1152));
                        arrayList.add(new Size(1920, 1080));
                    }
                } else if (C3817e80.c()) {
                    arrayList = new ArrayList();
                    if (str2.equals("0")) {
                        if (i == 34) {
                            arrayList.add(new Size(4128, 3096));
                            arrayList.add(new Size(4128, 2322));
                            arrayList.add(new Size(3088, 3088));
                            arrayList.add(new Size(3264, 2448));
                            arrayList.add(new Size(3264, 1836));
                            arrayList.add(new Size(2048, 1536));
                            arrayList.add(new Size(2048, 1152));
                            arrayList.add(new Size(1920, 1080));
                        } else if (i == 35) {
                            arrayList.add(new Size(2048, 1536));
                            arrayList.add(new Size(2048, 1152));
                            arrayList.add(new Size(1920, 1080));
                        }
                    } else if (str2.equals("1") && (i == 34 || i == 35)) {
                        arrayList.add(new Size(2576, 1932));
                        arrayList.add(new Size(2560, 1440));
                        arrayList.add(new Size(1920, 1920));
                        arrayList.add(new Size(2048, 1536));
                        arrayList.add(new Size(2048, 1152));
                        arrayList.add(new Size(1920, 1080));
                    }
                } else if ("REDMI".equalsIgnoreCase(str) && "joyeuse".equalsIgnoreCase(Build.DEVICE)) {
                    ArrayList arrayList4 = new ArrayList();
                    if (str2.equals("0") && i == 256) {
                        arrayList4.add(new Size(9280, 6944));
                    }
                    listEmptyList = arrayList4;
                } else {
                    listEmptyList = Collections.emptyList();
                }
            }
            listEmptyList = arrayList;
        }
        if (!listEmptyList.isEmpty()) {
            arrayList2.removeAll(listEmptyList);
        }
        arrayList2.isEmpty();
        return (Size[]) arrayList2.toArray(new Size[0]);
    }

    @Override // defpackage.InterfaceC5909ly
    public EnumC5105iy g() {
        Integer num = (Integer) ((CaptureResult) this.Q).get(CaptureResult.CONTROL_AE_STATE);
        EnumC5105iy enumC5105iy = EnumC5105iy.O;
        if (num == null) {
            return enumC5105iy;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return EnumC5105iy.P;
        }
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                return EnumC5105iy.S;
            }
            if (iIntValue == 3) {
                return EnumC5105iy.T;
            }
            if (iIntValue == 4) {
                return EnumC5105iy.R;
            }
            if (iIntValue != 5) {
                return enumC5105iy;
            }
        }
        return EnumC5105iy.Q;
    }

    @Override // defpackage.InterfaceC8015to2, defpackage.KM1
    public Object get() {
        C7464rl c7464rl = (C7464rl) this.P;
        int i = c7464rl.c;
        if (i == -1) {
            i = 5;
        }
        int i2 = c7464rl.b;
        if (i2 == -1) {
            i2 = 2;
        }
        C0670Gl c0670Gl = (C0670Gl) this.Q;
        int i3 = c0670Gl.e;
        int i4 = c7464rl.e;
        if (i4 != -1) {
            i3 = i4;
        }
        int iD = Wb3.d(c7464rl.d, i3, i2, c0670Gl.d);
        List list = C7197ql.e;
        C6956pr2 c6956pr2 = new C6956pr2(3);
        c6956pr2.P = -1;
        c6956pr2.Q = -1;
        c6956pr2.R = -1;
        c6956pr2.S = -1;
        c6956pr2.P = Integer.valueOf(i);
        c6956pr2.S = Integer.valueOf(i2);
        c6956pr2.R = Integer.valueOf(i3);
        c6956pr2.Q = Integer.valueOf(iD);
        return c6956pr2.c();
    }

    public boolean h(HI0 hi0, boolean z) {
        boolean zO = ((C7416rb) this.P).o(hi0);
        if (z) {
            return zO;
        }
        return zO || ((C7416rb) this.Q).o(hi0);
    }

    public int i() {
        Integer num = (Integer) ((CaptureResult) this.Q).get(CaptureResult.CONTROL_AF_MODE);
        if (num == null) {
            return 1;
        }
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1 || iIntValue == 2) {
                return 3;
            }
            if (iIntValue == 3 || iIntValue == 4) {
                return 4;
            }
            if (iIntValue != 5) {
                return 1;
            }
        }
        return 2;
    }

    @Override // defpackage.InterfaceC5909ly
    public EnumC5641ky j() {
        Integer num = (Integer) ((CaptureResult) this.Q).get(CaptureResult.CONTROL_AWB_STATE);
        EnumC5641ky enumC5641ky = EnumC5641ky.O;
        if (num == null) {
            return enumC5641ky;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return EnumC5641ky.P;
        }
        if (iIntValue == 1) {
            return EnumC5641ky.Q;
        }
        if (iIntValue != 2) {
            return iIntValue != 3 ? enumC5641ky : EnumC5641ky.S;
        }
        return EnumC5641ky.R;
    }

    @Override // defpackage.InterfaceC4442gU
    public Object k(C8795wi3 c8795wi3) {
        Bundle bundle;
        C3920eX1 c3920eX1 = (C3920eX1) this.P;
        c3920eX1.getClass();
        return (c8795wi3.i() && (bundle = (Bundle) c8795wi3.g()) != null && bundle.containsKey("google.messenger")) ? c3920eX1.a((Bundle) this.Q).j(ExecutorC3510d00.R, C6536oI.o0) : c8795wi3;
    }

    @Override // defpackage.InterfaceC5909ly
    public int l() {
        Integer num = (Integer) ((CaptureResult) this.Q).get(CaptureResult.FLASH_STATE);
        if (num == null) {
            return 1;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0 || iIntValue == 1) {
            return 2;
        }
        if (iIntValue != 2) {
            return (iIntValue == 3 || iIntValue == 4) ? 4 : 1;
        }
        return 3;
    }

    public LinkedHashSet m() {
        LinkedHashSet linkedHashSet;
        synchronized (this.P) {
            linkedHashSet = new LinkedHashSet(((LinkedHashMap) this.Q).values());
        }
        return linkedHashSet;
    }

    public void n(IN in) {
        synchronized (this.P) {
            try {
                in.getClass();
                for (String str : new LinkedHashSet((ArrayList) in.f)) {
                    ((LinkedHashMap) this.Q).put(str, in.d(str));
                }
            } catch (C0102Az e) {
                throw new DA0(e);
            }
        }
    }

    public boolean o() {
        return !(((C3582dF2) ((C7416rb) this.Q).R).isEmpty() && ((C3582dF2) ((C7416rb) this.P).R).isEmpty());
    }

    @Override // defpackage.InterfaceC1906Si0
    public void p(Throwable th) {
        switch (this.O) {
            case 6:
                C7824t60 c7824t60 = (C7824t60) this.Q;
                c7824t60.j.n.remove((Y50) this.P);
                boolean z = th instanceof MediaCodec.CodecException;
                C8360v60 c8360v60 = c7824t60.j;
                if (!z) {
                    c8360v60.b(0, th.getMessage(), th);
                    return;
                }
                MediaCodec.CodecException codecException = (MediaCodec.CodecException) th;
                c8360v60.getClass();
                c8360v60.b(1, codecException.getMessage(), codecException);
                return;
            case 10:
                throw new IllegalStateException("Future should never fail. Did it get completed by GC?", th);
            case 12:
                ((C3229bx) this.P).c(th);
                return;
            case TYPE_ENUM_VALUE:
                AbstractC3672db3.d();
                AW2 aw2 = (AW2) this.Q;
                if (((C8157uL1) this.P) == ((C8157uL1) aw2.P)) {
                    aw2.P = null;
                    return;
                }
                return;
            default:
                if (((TT1) ((AW2) this.P).Q).g) {
                    return;
                }
                boolean z2 = th instanceof C0195Bw0;
                C2944as2 c2944as2 = (C2944as2) this.Q;
                if (z2) {
                    C4561gv1 c4561gv1 = c2944as2.Q;
                    c4561gv1.getClass();
                    AbstractC3672db3.d();
                    ((C0046Al) c4561gv1.f).h.a((C0195Bw0) th);
                } else {
                    C4561gv1 c4561gv2 = c2944as2.Q;
                    C0195Bw0 c0195Bw0 = new C0195Bw0(2, "Failed to submit capture request", th);
                    c4561gv2.getClass();
                    AbstractC3672db3.d();
                    ((C0046Al) c4561gv2.f).h.a(c0195Bw0);
                }
                c2944as2.P.q();
                return;
        }
    }

    @Override // defpackage.InterfaceC5909ly
    public CaptureResult q() {
        return (CaptureResult) this.Q;
    }

    @Override // defpackage.InterfaceC5909ly
    public EnumC5373jy r() {
        Integer num = (Integer) ((CaptureResult) this.Q).get(CaptureResult.CONTROL_AF_STATE);
        EnumC5373jy enumC5373jy = EnumC5373jy.O;
        if (num == null) {
            return enumC5373jy;
        }
        switch (num.intValue()) {
            case 0:
                return EnumC5373jy.P;
            case 1:
            case 3:
                return EnumC5373jy.Q;
            case 2:
                return EnumC5373jy.R;
            case 4:
                return EnumC5373jy.T;
            case 5:
                return EnumC5373jy.U;
            case 6:
                return EnumC5373jy.S;
            default:
                return enumC5373jy;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0054  */
    /* JADX WARN: Code duplicated, block: B:38:0x0059  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b2  */
    public void s(int i, String str) {
        boolean z;
        Object nu1;
        boolean z2;
        char c;
        C8359v6 c8359v6;
        String str2;
        Object nu2;
        boolean z3;
        boolean z4;
        C4253fl1 c4253fl1 = ((C3937eb1) this.P).f0;
        if (c4253fl1 != null) {
            C6931pl1 c6931pl1 = C8806wl1.b;
            if (c6931pl1.b) {
                List list = (List) c4253fl1.i;
                long jCurrentTimeMillis = System.currentTimeMillis();
                synchronized (c6931pl1) {
                    z4 = ((!c6931pl1.b || (c6931pl1.c > jCurrentTimeMillis ? 1 : (c6931pl1.c == jCurrentTimeMillis ? 0 : -1)) > 0) || c6931pl1.b(jCurrentTimeMillis) || c6931pl1.h(jCurrentTimeMillis - 12000, jCurrentTimeMillis)) ? false : !AbstractC0048Al1.a(str, list);
                }
                if (z4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            } else {
                z3 = false;
            }
            if (z3) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (z) {
            return;
        }
        H7 h7 = (H7) this.Q;
        if (h7.t0) {
            return;
        }
        h7.V0();
        try {
            nu1 = (Boolean) h7.t.a();
            nu1.getClass();
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        boolean zBooleanValue = ((Boolean) nu1).booleanValue();
        C8890x5 c8890x5 = h7.E;
        if (!zBooleanValue || c8890x5 == null) {
            z2 = false;
        } else {
            try {
                nu2 = (Boolean) EZ0.X.a();
            } catch (Throwable th2) {
                nu2 = new NU1(th2);
            }
            Object obj2 = Boolean.FALSE;
            if (nu2 instanceof NU1) {
                nu2 = obj2;
            }
            if (((Boolean) nu2).booleanValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        String str3 = "changed";
        synchronized (h7.C) {
            try {
                if (h7.t0) {
                    return;
                }
                if (i != h7.Z) {
                    h7.Z = i;
                    h7.a0 = 0;
                }
                C8359v6 c8359v7 = h7.Y;
                boolean z5 = h7.T.get();
                boolean z6 = h7.X != null;
                boolean z7 = (h7.j0() == null && !(h7.o0.isEmpty() ^ true) && h7.F0 == null && h7.z0.b == null) ? false : true;
                String str4 = c8359v7 != null ? c8359v7.b : null;
                int i2 = h7.a0;
                String strB = AbstractC8606w13.b(str);
                if (!zBooleanValue) {
                    c = 3;
                } else if (!z5) {
                    c = 4;
                } else if (z6) {
                    c = 5;
                } else if (z7) {
                    c = 6;
                } else if (z2) {
                    c = 7;
                } else if (AbstractC8606w13.a(strB) < 2) {
                    c = '\b';
                } else if (str4 == null || !str4.equals(strB)) {
                    c = i2 >= 3 ? '\t' : (char) 1;
                } else {
                    c = 2;
                }
                if (c == 2) {
                    return;
                }
                if (c8359v7 != null) {
                    h7.Y = null;
                    if (c == 3) {
                        str3 = "off";
                    }
                } else {
                    c8359v7 = null;
                }
                if (c == 1) {
                    h7.a0++;
                    c8359v6 = new C8359v6(str, AbstractC8606w13.b(str), h7.a0, new XD0((SD0) h7.B.O.N(Rg3.X)));
                    h7.Y = c8359v6;
                    c = 0;
                } else {
                    c8359v6 = null;
                }
                int i3 = h7.a0;
                if (c8359v7 != null) {
                    h7.f0(c8359v7, str3, "");
                }
                if (c != 0) {
                    if (c == 3 || c == 5) {
                        c = 0;
                    }
                    if (c != 0) {
                        InterfaceC0139Bi0 interfaceC0139Bi0 = h7.r;
                        switch (c) {
                            case 1:
                                str2 = "go";
                                break;
                            case 2:
                                str2 = "same";
                                break;
                            case 3:
                                str2 = "off";
                                break;
                            case 4:
                                str2 = "first_turn";
                                break;
                            case 5:
                                str2 = "turn_running";
                                break;
                            case 6:
                                str2 = "picture";
                                break;
                            case 7:
                                str2 = "room_busy";
                                break;
                            case '\b':
                                str2 = "short";
                                break;
                            case '\t':
                                str2 = "cap";
                                break;
                            default:
                                throw null;
                        }
                        StringBuilder sbL = AbstractC1329Mu.l("AGENTIC spec skipped why=", str.length(), str2, " chars=", " starts=");
                        sbL.append(i3);
                        interfaceC0139Bi0.k(sbL.toString());
                    }
                }
                if (c8359v6 != null) {
                    StringBuilder sbK = AbstractC1329Mu.k(c8359v6.a.length(), AbstractC8606w13.a(AbstractC8606w13.b(c8359v6.a)), "AGENTIC spec start chars=", " words=", " n=");
                    sbK.append(c8359v6.c);
                    h7.r.k(sbK.toString());
                    C3639dU c3639dU = h7.B;
                    AbstractC5030if3.f(c3639dU, null, 0, new C2741a7(h7, c8359v6, null), 3);
                    AbstractC5030if3.f(c3639dU, null, 0, new C3009b7(h7, c8359v6, null), 3);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public void t(String str) {
        C8359v6 c8359v6;
        H7 h7 = (H7) this.Q;
        synchronized (h7.C) {
            c8359v6 = h7.Y;
            h7.Y = null;
        }
        if (c8359v6 == null) {
            return;
        }
        h7.f0(c8359v6, str, "");
    }

    public /* synthetic */ C7131qW2(Object obj, Object obj2, boolean z, int i) {
        this.O = i;
        this.Q = obj;
        this.P = obj2;
    }

    public C7131qW2(WorkDatabase workDatabase) {
        this.O = 0;
        this.P = workDatabase;
        this.Q = new MY(workDatabase, 3);
    }

    public C7131qW2(int i) {
        this.O = i;
        switch (i) {
            case 5:
                this.P = new C7416rb(2);
                this.Q = new C7416rb(2);
                break;
            case TYPE_SINT64_VALUE:
                this.P = new Random();
                this.Q = new C8791wi();
                break;
            default:
                this.P = new Object();
                this.Q = new LinkedHashMap();
                new HashSet();
                break;
        }
    }

    public C7131qW2(C9625zp0 c9625zp0, GM2 gm2) {
        this.O = 8;
        this.P = c9625zp0;
        this.Q = Th3.a();
    }

    public C7131qW2(String str, int i) {
        this.O = i;
        switch (i) {
            case 11:
                this.P = (V80) DZ.a.d(V80.class);
                this.Q = new C7957tc(str);
                break;
            default:
                this.P = AbstractC8538vl1.q(str);
                this.Q = Z93.i(Z93.g(str));
                break;
        }
    }
}
