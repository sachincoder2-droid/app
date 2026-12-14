package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import android.media.Image;
import android.os.Parcel;
import androidx.security.crypto.MasterKey;
import com.google.android.libraries.barhopper.BarhopperV3;
import com.google.android.libraries.barhopper.MultiScaleDecodingOptions;
import com.google.android.libraries.barhopper.MultiScaleDetectionOptions;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: mZ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class BinderC6071mZ2 extends O03 implements InterfaceC5391k13 {
    public static final int[] d = {5, 7, 7, 7, 5, 5};
    public static final double[][] e;
    public final Context a;
    public final Q03 b;
    public BarhopperV3 c;

    static {
        double[] dArr = new double[2];
        // fill-array-data instruction
        dArr[0] = 0.5d;
        dArr[1] = 1.0d;
        e = new double[][]{new double[]{0.075d, 1.0d}, new double[]{0.1d, 1.0d}, new double[]{0.125d, 1.0d}, new double[]{0.2d, 2.0d}, new double[]{0.2d, 0.5d}, new double[]{0.15d, 1.0d}, new double[]{0.2d, 1.0d}, new double[]{0.25d, 1.0d}, new double[]{0.35d, 2.0d}, new double[]{0.35d, 0.5d}, new double[]{0.35d, 3.0d}, new double[]{0.35d, 0.3333d}, new double[]{0.3d, 1.0d}, new double[]{0.4d, 1.0d}, dArr, new double[]{0.5d, 2.0d}, new double[]{0.5d, 0.5d}, new double[]{0.5d, 3.0d}, new double[]{0.5d, 0.3333d}, new double[]{0.6d, 1.0d}, new double[]{0.8d, 1.0d}, new double[]{1.0d, 1.0d}, new double[]{0.65d, 2.0d}, new double[]{0.65d, 0.5d}, new double[]{0.65d, 3.0d}, new double[]{0.65d, 0.3333d}, new double[]{1.0d, 1.0d}, new double[]{0.8d, 2.0d}, new double[]{0.8d, 0.5d}, new double[]{0.8d, 3.0d}, new double[]{0.8d, 0.3333d}, new double[]{1.0d, 1.0d}, new double[]{0.95d, 2.0d}, new double[]{0.95d, 0.5d}, new double[]{0.95d, 3.0d}, new double[]{0.95d, 0.3333d}};
    }

    public BinderC6071mZ2(Context context, Q03 q03) {
        super("com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
        this.a = context;
        this.b = q03;
    }

    public static C3780e03 c(Nb3 nb3, String str, String str2) {
        if (nb3 == null || str == null) {
            return null;
        }
        Matcher matcher = Pattern.compile(str2).matcher(str);
        return new C3780e03(nb3.s(), nb3.q(), nb3.n(), nb3.o(), nb3.p(), nb3.r(), nb3.u(), matcher.find() ? matcher.group(1) : null);
    }

    @Override // defpackage.O03
    public final boolean a(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            b();
            parcel2.writeNoException();
        } else if (i == 2) {
            BarhopperV3 barhopperV3 = this.c;
            if (barhopperV3 != null) {
                barhopperV3.close();
                this.c = null;
            }
            parcel2.writeNoException();
        } else if (i == 3) {
            InterfaceC2270Vv0 interfaceC2270Vv0H = BinderC9626zp1.h(parcel.readStrongBinder());
            U13 u13 = (U13) O13.a(parcel, U13.CREATOR);
            O13.b(parcel);
            RecognitionOptions recognitionOptions = new RecognitionOptions();
            Q03 q03 = this.b;
            recognitionOptions.a(q03.O);
            recognitionOptions.f(q03.P);
            recognitionOptions.b();
            recognitionOptions.c();
            ArrayList arrayListG = g(interfaceC2270Vv0H, u13, recognitionOptions);
            parcel2.writeNoException();
            parcel2.writeTypedList(arrayListG);
        } else if (i == 4) {
            InterfaceC2270Vv0 interfaceC2270Vv0H2 = BinderC9626zp1.h(parcel.readStrongBinder());
            U13 u14 = (U13) O13.a(parcel, U13.CREATOR);
            U03 u03 = (U03) O13.a(parcel, U03.CREATOR);
            O13.b(parcel);
            RecognitionOptions recognitionOptions2 = new RecognitionOptions();
            Q03 q04 = this.b;
            recognitionOptions2.a(q04.O);
            recognitionOptions2.f(q04.P);
            recognitionOptions2.b();
            recognitionOptions2.c();
            MultiScaleDecodingOptions multiScaleDecodingOptions = new MultiScaleDecodingOptions();
            multiScaleDecodingOptions.a(u03.O.O);
            C9410z13 c9410z13 = u03.O;
            multiScaleDecodingOptions.b(c9410z13.P);
            multiScaleDecodingOptions.c(c9410z13.Q);
            recognitionOptions2.d(multiScaleDecodingOptions);
            MultiScaleDetectionOptions multiScaleDetectionOptions = new MultiScaleDetectionOptions();
            multiScaleDetectionOptions.a(c9410z13.O);
            recognitionOptions2.e(multiScaleDetectionOptions);
            recognitionOptions2.g(u03.Q);
            ArrayList arrayListG2 = g(interfaceC2270Vv0H2, u14, recognitionOptions2);
            parcel2.writeNoException();
            parcel2.writeTypedList(arrayListG2);
        } else {
            if (i != 5) {
                return false;
            }
            O13.b(parcel);
            b();
            parcel2.writeNoException();
        }
        return true;
    }

    public final void b() {
        Context context = this.a;
        if (this.c != null) {
            return;
        }
        BarhopperV3 barhopperV3 = new BarhopperV3();
        System.loadLibrary("barhopper_v3");
        this.c = barhopperV3;
        W63 w63N = C5426k83.n();
        J33 j33N = D43.n();
        int i = 16;
        int i2 = 0;
        for (int i3 = 0; i3 < 6; i3++) {
            H03 h03N = Q13.n();
            h03N.f();
            Q13.r((Q13) h03N.P, i);
            h03N.f();
            Q13.o((Q13) h03N.P, i);
            for (int i4 = 0; i4 < d[i3]; i4++) {
                double[] dArr = e[i2];
                double d2 = dArr[0] * 320.0d;
                float fSqrt = (float) Math.sqrt(dArr[1]);
                float f = (float) d2;
                h03N.f();
                Q13.p((Q13) h03N.P, f / fSqrt);
                h03N.f();
                Q13.q((Q13) h03N.P, f * fSqrt);
                i2++;
            }
            i += i;
            j33N.f();
            D43.o((D43) j33N.P, (Q13) h03N.c());
        }
        w63N.f();
        C5426k83.o((C5426k83) w63N.P, (D43) j33N.c());
        try {
            InputStream inputStreamOpen = context.getAssets().open("mlkit_barcode_models/barcode_ssd_mobilenet_v1_dmp25_quant.tflite");
            try {
                InputStream inputStreamOpen2 = context.getAssets().open("mlkit_barcode_models/oned_auto_regressor_mobile.tflite");
                try {
                    InputStream inputStreamOpen3 = context.getAssets().open("mlkit_barcode_models/oned_feature_extractor_mobile.tflite");
                    try {
                        BarhopperV3 barhopperV4 = this.c;
                        Je3.h(barhopperV4);
                        Ja3 ja3N = C5070ip.n();
                        X23 x23T = X23.t(inputStreamOpen);
                        w63N.f();
                        C5426k83.p((C5426k83) w63N.P, x23T);
                        ja3N.f();
                        C5070ip.o((C5070ip) ja3N.P, (C5426k83) w63N.c());
                        C8482vZ2 c8482vZ2N = C8750wZ2.n();
                        X23 x23T2 = X23.t(inputStreamOpen2);
                        c8482vZ2N.f();
                        C8750wZ2.p((C8750wZ2) c8482vZ2N.P, x23T2);
                        X23 x23T3 = X23.t(inputStreamOpen3);
                        c8482vZ2N.f();
                        C8750wZ2.o((C8750wZ2) c8482vZ2N.P, x23T3);
                        ja3N.f();
                        C5070ip.p((C5070ip) ja3N.P, (C8750wZ2) c8482vZ2N.c());
                        barhopperV4.c((C5070ip) ja3N.c());
                        if (inputStreamOpen3 != null) {
                            inputStreamOpen3.close();
                        }
                        if (inputStreamOpen2 != null) {
                            inputStreamOpen2.close();
                        }
                        if (inputStreamOpen != null) {
                            inputStreamOpen.close();
                        }
                    } catch (Throwable th) {
                        if (inputStreamOpen3 != null) {
                            try {
                                inputStreamOpen3.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    if (inputStreamOpen2 != null) {
                        try {
                            inputStreamOpen2.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                    }
                    throw th3;
                }
            } catch (Throwable th5) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                }
                throw th5;
            }
        } catch (IOException e2) {
            throw new IllegalStateException("Failed to open Barcode models", e2);
        }
    }

    public final C4803hp f(ByteBuffer byteBuffer, U13 u13, RecognitionOptions recognitionOptions) {
        BarhopperV3 barhopperV3 = this.c;
        Je3.h(barhopperV3);
        Je3.h(byteBuffer);
        if (byteBuffer.isDirect()) {
            return barhopperV3.d(u13.P, u13.Q, byteBuffer, recognitionOptions);
        }
        if (byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            return barhopperV3.g(u13.P, u13.Q, byteBuffer.array(), recognitionOptions);
        }
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return barhopperV3.g(u13.P, u13.Q, bArr, recognitionOptions);
    }

    public final ArrayList g(InterfaceC2270Vv0 interfaceC2270Vv0, U13 u13, RecognitionOptions recognitionOptions) {
        C4803hp c4803hpM;
        Matrix matrix;
        C6994q03 c6994q03;
        C8601w03 c8601w03;
        C8869x03 c8869x03;
        C03 c03;
        B03 b03;
        C7261r03 c7261r03;
        C4316g03 c4316g03;
        C5118j03 c5118j03;
        C5922m03 c5922m03;
        int i;
        int i2;
        String strN;
        int i3;
        byte[] bArr;
        int i4;
        Point[] pointArr;
        int i5;
        int i6;
        C8601w03[] c8601w03Arr;
        C6994q03[] c6994q03Arr;
        C2978b03[] c2978b03Arr;
        String strN2;
        String strN3;
        int i7 = 1;
        int i8 = u13.O;
        int i9 = 0;
        int i10 = -1;
        if (i8 == -1) {
            BarhopperV3 barhopperV3 = this.c;
            Je3.h(barhopperV3);
            c4803hpM = barhopperV3.m((Bitmap) BinderC9626zp1.i(interfaceC2270Vv0), recognitionOptions);
        } else if (i8 == 17) {
            c4803hpM = f((ByteBuffer) BinderC9626zp1.i(interfaceC2270Vv0), u13, recognitionOptions);
        } else if (i8 != 35) {
            if (i8 != 842094169) {
                throw new IllegalArgumentException("Unsupported image format: " + u13.O);
            }
            c4803hpM = f((ByteBuffer) BinderC9626zp1.i(interfaceC2270Vv0), u13, recognitionOptions);
        } else {
            Image image = (Image) BinderC9626zp1.i(interfaceC2270Vv0);
            Je3.h(image);
            c4803hpM = f(image.getPlanes()[0].getBuffer(), u13, recognitionOptions);
        }
        ArrayList arrayList = new ArrayList();
        W33 w33 = null;
        int i11 = u13.R;
        if (i11 == 0) {
            matrix = null;
        } else {
            matrix = new Matrix();
            int i12 = u13.P;
            int i13 = u13.Q;
            matrix.postTranslate((-i12) / 2.0f, (-i13) / 2.0f);
            matrix.postRotate(i11 * 90);
            int i14 = i11 % 2;
            int i15 = i14 != 0 ? i13 : i12;
            if (i14 == 0) {
                i12 = i13;
            }
            matrix.postTranslate(i15 / 2.0f, i12 / 2.0f);
        }
        for (K13 k13 : c4803hpM.o()) {
            int i16 = 5;
            if (k13.o() > 0 && matrix != null) {
                float[] fArr = new float[8];
                InterfaceC5138j43 interfaceC5138j43A = k13.A();
                int iO = k13.o();
                for (int i17 = i9; i17 < iO; i17 += i7) {
                    int i18 = i17 + i17;
                    fArr[i18] = ((HZ2) interfaceC5138j43A.get(i17)).n();
                    fArr[i18 + 1] = ((HZ2) interfaceC5138j43A.get(i17)).o();
                }
                matrix.mapPoints(fArr);
                int i19 = i9;
                while (i19 < iO) {
                    M33 m33 = (M33) k13.m(i16, w33);
                    m33.b(k13);
                    K03 k03 = (K03) m33;
                    int i20 = i19 + i19;
                    EZ2 ez2P = HZ2.p();
                    int i21 = (int) fArr[i20];
                    ez2P.f();
                    HZ2.q((HZ2) ez2P.P, i21);
                    int i22 = (int) fArr[i20 + i7];
                    ez2P.f();
                    HZ2.r((HZ2) ez2P.P, i22);
                    HZ2 hz2 = (HZ2) ez2P.c();
                    k03.f();
                    K13.B((K13) k03.P, (i19 + i11) % iO, hz2);
                    k13 = (K13) k03.c();
                    i19 += i7;
                    w33 = null;
                    i16 = 5;
                }
            }
            if (k13.F()) {
                Wh3 wh3T = k13.t();
                c6994q03 = new C6994q03(wh3T.r() + i10, wh3T.o(), wh3T.q(), wh3T.p());
            } else {
                c6994q03 = null;
            }
            if (k13.H()) {
                C6468o23 c6468o23P = k13.p();
                c8601w03 = new C8601w03(c6468o23P.p() + i10, c6468o23P.o());
            } else {
                c8601w03 = null;
            }
            if (k13.I()) {
                PZ2 pz2V = k13.v();
                c8869x03 = new C8869x03(pz2V.o(), pz2V.p());
            } else {
                c8869x03 = null;
            }
            if (k13.K()) {
                C4584h03 c4584h03X = k13.x();
                c03 = new C03(c4584h03X.p(), c4584h03X.q() + i10, c4584h03X.o());
            } else {
                c03 = null;
            }
            if (k13.J()) {
                XZ2 xz2W = k13.w();
                b03 = new B03(xz2W.o(), xz2W.p());
            } else {
                b03 = null;
            }
            if (k13.G()) {
                fj3 fj3VarU = k13.u();
                c7261r03 = new C7261r03(fj3VarU.n(), fj3VarU.o());
            } else {
                c7261r03 = null;
            }
            if (k13.C()) {
                Bd3 bd3Q = k13.q();
                String strU = bd3Q.u();
                String strQ = bd3Q.q();
                String strR = bd3Q.r();
                String strS = bd3Q.s();
                String strT = bd3Q.t();
                Nb3 nb3O = bd3Q.o();
                if (k13.y().p()) {
                    X23 x23Y = k13.y();
                    x23Y.getClass();
                    Charset charset = AbstractC5674l43.a;
                    strN2 = x23Y.g() == 0 ? "" : x23Y.n();
                } else {
                    strN2 = null;
                }
                C3780e03 c3780e03C = c(nb3O, strN2, "DTSTART:([0-9TZ]*)");
                Nb3 nb3N = bd3Q.n();
                if (k13.y().p()) {
                    X23 x23Y2 = k13.y();
                    x23Y2.getClass();
                    Charset charset2 = AbstractC5674l43.a;
                    strN3 = x23Y2.g() == 0 ? "" : x23Y2.n();
                } else {
                    strN3 = null;
                }
                c4316g03 = new C4316g03(strU, strQ, strR, strS, strT, c3780e03C, c(nb3N, strN3, "DTEND:([0-9TZ]*)"));
            } else {
                c4316g03 = null;
            }
            if (k13.D()) {
                Pe3 pe3R = k13.r();
                C4862i23 c4862i23N = pe3R.n();
                C8065u03 c8065u03 = c4862i23N != null ? new C8065u03(c4862i23N.p(), c4862i23N.t(), c4862i23N.s(), c4862i23N.o(), c4862i23N.r(), c4862i23N.q(), c4862i23N.u()) : null;
                String strP = pe3R.p();
                String strQ2 = pe3R.q();
                InterfaceC5138j43 interfaceC5138j43T = pe3R.t();
                if (interfaceC5138j43T.isEmpty()) {
                    c8601w03Arr = null;
                } else {
                    C8601w03[] c8601w03Arr2 = new C8601w03[interfaceC5138j43T.size()];
                    int i23 = 0;
                    while (i23 < interfaceC5138j43T.size()) {
                        c8601w03Arr2[i23] = new C8601w03(((C6468o23) interfaceC5138j43T.get(i23)).p() + i10, ((C6468o23) interfaceC5138j43T.get(i23)).o());
                        i23 += i7;
                        i10 = -1;
                    }
                    c8601w03Arr = c8601w03Arr2;
                }
                InterfaceC5138j43 interfaceC5138j43S = pe3R.s();
                if (interfaceC5138j43S.isEmpty()) {
                    c6994q03Arr = null;
                } else {
                    C6994q03[] c6994q03Arr2 = new C6994q03[interfaceC5138j43S.size()];
                    for (int i24 = 0; i24 < interfaceC5138j43S.size(); i24++) {
                        c6994q03Arr2[i24] = new C6994q03(((Wh3) interfaceC5138j43S.get(i24)).r() - 1, ((Wh3) interfaceC5138j43S.get(i24)).o(), ((Wh3) interfaceC5138j43S.get(i24)).q(), ((Wh3) interfaceC5138j43S.get(i24)).p());
                    }
                    c6994q03Arr = c6994q03Arr2;
                }
                String[] strArr = (String[]) pe3R.u().toArray(new String[0]);
                InterfaceC5138j43 interfaceC5138j43R = pe3R.r();
                if (interfaceC5138j43R.isEmpty()) {
                    c2978b03Arr = null;
                } else {
                    C2978b03[] c2978b03Arr2 = new C2978b03[interfaceC5138j43R.size()];
                    for (int i25 = 0; i25 < interfaceC5138j43R.size(); i25++) {
                        c2978b03Arr2[i25] = new C2978b03(((C3790e23) interfaceC5138j43R.get(i25)).o() - 1, (String[]) ((C3790e23) interfaceC5138j43R.get(i25)).n().toArray(new String[0]));
                    }
                    c2978b03Arr = c2978b03Arr2;
                }
                c5118j03 = new C5118j03(c8065u03, strP, strQ2, c8601w03Arr, c6994q03Arr, strArr, c2978b03Arr);
            } else {
                c5118j03 = null;
            }
            if (k13.E()) {
                Rf3 rf3S = k13.s();
                c5922m03 = new C5922m03(rf3S.t(), rf3S.v(), rf3S.B(), rf3S.z(), rf3S.w(), rf3S.q(), rf3S.o(), rf3S.p(), rf3S.r(), rf3S.A(), rf3S.x(), rf3S.u(), rf3S.s(), rf3S.y());
            } else {
                c5922m03 = null;
            }
            switch (k13.L() - 1) {
                case 0:
                    i = 0;
                    break;
                case 1:
                    i = 1;
                    break;
                case 2:
                    i = 2;
                    break;
                case 3:
                    i = 4;
                    break;
                case 4:
                    i = 8;
                    break;
                case 5:
                    i2 = 16;
                    i = i2;
                    break;
                case 6:
                    i2 = 32;
                    i = i2;
                    break;
                case 7:
                    i2 = 64;
                    i = i2;
                    break;
                case 8:
                    i2 = 128;
                    i = i2;
                    break;
                case 9:
                    i2 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                    i = i2;
                    break;
                case 10:
                    i2 = 512;
                    i = i2;
                    break;
                case 11:
                    i2 = 1024;
                    i = i2;
                    break;
                case 12:
                    i2 = 2048;
                    i = i2;
                    break;
                case TYPE_UINT32_VALUE:
                    i2 = 4096;
                    i = i2;
                    break;
                default:
                    i = -1;
                    break;
            }
            String strZ = k13.z();
            if (k13.y().p()) {
                X23 x23Y3 = k13.y();
                x23Y3.getClass();
                Charset charset3 = AbstractC5674l43.a;
                strN = x23Y3.g() != 0 ? x23Y3.n() : "";
            } else {
                strN = null;
            }
            X23 x23Y4 = k13.y();
            int iG = x23Y4.g();
            if (iG == 0) {
                bArr = AbstractC5674l43.b;
                i3 = 0;
            } else {
                byte[] bArr2 = new byte[iG];
                i3 = 0;
                x23Y4.h(0, bArr2, 0, iG);
                bArr = bArr2;
            }
            InterfaceC5138j43 interfaceC5138j43A2 = k13.A();
            if (interfaceC5138j43A2.isEmpty()) {
                i4 = 1;
                pointArr = null;
            } else {
                Point[] pointArr2 = new Point[interfaceC5138j43A2.size()];
                for (int i26 = i3; i26 < interfaceC5138j43A2.size(); i26++) {
                    pointArr2[i26] = new Point(((HZ2) interfaceC5138j43A2.get(i26)).n(), ((HZ2) interfaceC5138j43A2.get(i26)).o());
                }
                i4 = 1;
                pointArr = pointArr2;
            }
            switch (k13.n() - 1) {
                case 1:
                    i5 = i4;
                    continue;
                    arrayList.add(new F03(i, strZ, strN, bArr, pointArr, i5, c6994q03, c8601w03, c8869x03, c03, b03, c7261r03, c4316g03, c5118j03, c5922m03));
                    i10 = -1;
                    i9 = i3;
                    i7 = i4;
                    w33 = null;
                    break;
                case 2:
                    i5 = 2;
                    continue;
                    arrayList.add(new F03(i, strZ, strN, bArr, pointArr, i5, c6994q03, c8601w03, c8869x03, c03, b03, c7261r03, c4316g03, c5118j03, c5922m03));
                    i10 = -1;
                    i9 = i3;
                    i7 = i4;
                    w33 = null;
                    break;
                case 3:
                    i6 = 3;
                    break;
                case 4:
                    i5 = 4;
                    continue;
                    arrayList.add(new F03(i, strZ, strN, bArr, pointArr, i5, c6994q03, c8601w03, c8869x03, c03, b03, c7261r03, c4316g03, c5118j03, c5922m03));
                    i10 = -1;
                    i9 = i3;
                    i7 = i4;
                    w33 = null;
                    break;
                case 5:
                    i5 = 5;
                    continue;
                    arrayList.add(new F03(i, strZ, strN, bArr, pointArr, i5, c6994q03, c8601w03, c8869x03, c03, b03, c7261r03, c4316g03, c5118j03, c5922m03));
                    i10 = -1;
                    i9 = i3;
                    i7 = i4;
                    w33 = null;
                    break;
                case 6:
                    i6 = 6;
                    break;
                case 7:
                    i6 = 7;
                    break;
                case 8:
                    i5 = 8;
                    continue;
                    arrayList.add(new F03(i, strZ, strN, bArr, pointArr, i5, c6994q03, c8601w03, c8869x03, c03, b03, c7261r03, c4316g03, c5118j03, c5922m03));
                    i10 = -1;
                    i9 = i3;
                    i7 = i4;
                    w33 = null;
                    break;
                case 9:
                    i6 = 9;
                    break;
                case 10:
                    i6 = 10;
                    break;
                case 11:
                    i6 = 11;
                    break;
                case 12:
                    i6 = 12;
                    break;
                default:
                    i5 = i3;
                    continue;
                    arrayList.add(new F03(i, strZ, strN, bArr, pointArr, i5, c6994q03, c8601w03, c8869x03, c03, b03, c7261r03, c4316g03, c5118j03, c5922m03));
                    i10 = -1;
                    i9 = i3;
                    i7 = i4;
                    w33 = null;
                    break;
            }
            i5 = i6;
            arrayList.add(new F03(i, strZ, strN, bArr, pointArr, i5, c6994q03, c8601w03, c8869x03, c03, b03, c7261r03, c4316g03, c5118j03, c5922m03));
            i10 = -1;
            i9 = i3;
            i7 = i4;
            w33 = null;
        }
        return arrayList;
    }
}
