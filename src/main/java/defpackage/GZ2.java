package defpackage;

import android.app.PendingIntent;
import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* JADX INFO: loaded from: classes.dex */
public final class GZ2 implements Parcelable.Creator {
    public final /* synthetic */ int a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                int iQ = AbstractC2899ah3.q(parcel);
                String strF = null;
                String strF2 = null;
                while (parcel.dataPosition() < iQ) {
                    int i = parcel.readInt();
                    char c = (char) i;
                    if (c == 2) {
                        strF = AbstractC2899ah3.f(parcel, i);
                    } else if (c != 3) {
                        AbstractC2899ah3.p(parcel, i);
                    } else {
                        strF2 = AbstractC2899ah3.f(parcel, i);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ);
                C7178qg3 c7178qg3 = new C7178qg3();
                c7178qg3.O = strF;
                c7178qg3.P = strF2;
                return c7178qg3;
            case 1:
                int iQ2 = AbstractC2899ah3.q(parcel);
                int iM = 0;
                String strF3 = null;
                String strF4 = null;
                while (parcel.dataPosition() < iQ2) {
                    int i2 = parcel.readInt();
                    char c2 = (char) i2;
                    if (c2 == 2) {
                        strF3 = AbstractC2899ah3.f(parcel, i2);
                    } else if (c2 == 3) {
                        strF4 = AbstractC2899ah3.f(parcel, i2);
                    } else if (c2 != 4) {
                        AbstractC2899ah3.p(parcel, i2);
                    } else {
                        iM = AbstractC2899ah3.m(parcel, i2);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ2);
                Wg3 wg3 = new Wg3();
                wg3.O = strF3;
                wg3.P = strF4;
                wg3.Q = iM;
                return wg3;
            case 2:
                int iQ3 = AbstractC2899ah3.q(parcel);
                int iM2 = 0;
                boolean zK = false;
                while (parcel.dataPosition() < iQ3) {
                    int i3 = parcel.readInt();
                    char c3 = (char) i3;
                    if (c3 == 2) {
                        iM2 = AbstractC2899ah3.m(parcel, i3);
                    } else if (c3 != 3) {
                        AbstractC2899ah3.p(parcel, i3);
                    } else {
                        zK = AbstractC2899ah3.k(parcel, i3);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ3);
                MZ2 mz2 = new MZ2();
                mz2.O = iM2;
                mz2.P = zK;
                return mz2;
            case 3:
                int iQ4 = AbstractC2899ah3.q(parcel);
                int iM3 = 0;
                boolean zK2 = false;
                boolean zK3 = false;
                int iM4 = 0;
                int iM5 = 0;
                while (parcel.dataPosition() < iQ4) {
                    int i4 = parcel.readInt();
                    char c4 = (char) i4;
                    if (c4 == 1) {
                        iM3 = AbstractC2899ah3.m(parcel, i4);
                    } else if (c4 == 2) {
                        zK2 = AbstractC2899ah3.k(parcel, i4);
                    } else if (c4 == 3) {
                        zK3 = AbstractC2899ah3.k(parcel, i4);
                    } else if (c4 == 4) {
                        iM4 = AbstractC2899ah3.m(parcel, i4);
                    } else if (c4 != 5) {
                        AbstractC2899ah3.p(parcel, i4);
                    } else {
                        iM5 = AbstractC2899ah3.m(parcel, i4);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ4);
                return new MW1(iM3, zK2, zK3, iM4, iM5);
            case 4:
                int iQ5 = AbstractC2899ah3.q(parcel);
                String[] strArrG = null;
                int iM6 = 0;
                while (parcel.dataPosition() < iQ5) {
                    int i5 = parcel.readInt();
                    char c5 = (char) i5;
                    if (c5 == 1) {
                        iM6 = AbstractC2899ah3.m(parcel, i5);
                    } else if (c5 != 2) {
                        AbstractC2899ah3.p(parcel, i5);
                    } else {
                        strArrG = AbstractC2899ah3.g(parcel, i5);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ5);
                return new C2978b03(iM6, strArrG);
            case 5:
                int iQ6 = AbstractC2899ah3.q(parcel);
                int iM7 = 0;
                int iM8 = 0;
                int iM9 = 0;
                int iM10 = 0;
                long jN = 0;
                while (parcel.dataPosition() < iQ6) {
                    int i6 = parcel.readInt();
                    char c6 = (char) i6;
                    if (c6 == 2) {
                        iM7 = AbstractC2899ah3.m(parcel, i6);
                    } else if (c6 == 3) {
                        iM8 = AbstractC2899ah3.m(parcel, i6);
                    } else if (c6 == 4) {
                        iM9 = AbstractC2899ah3.m(parcel, i6);
                    } else if (c6 == 5) {
                        jN = AbstractC2899ah3.n(parcel, i6);
                    } else if (c6 != 6) {
                        AbstractC2899ah3.p(parcel, i6);
                    } else {
                        iM10 = AbstractC2899ah3.m(parcel, i6);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ6);
                return new C3513d03(iM7, iM8, iM9, iM10, jN);
            case 6:
                int iQ7 = AbstractC2899ah3.q(parcel);
                String strF5 = null;
                String strF6 = null;
                byte[] bArrD = null;
                Point[] pointArr = null;
                C6994q03 c6994q03 = null;
                C8601w03 c8601w03 = null;
                C8869x03 c8869x03 = null;
                C03 c03 = null;
                B03 b03 = null;
                C7261r03 c7261r03 = null;
                C4316g03 c4316g03 = null;
                C5118j03 c5118j03 = null;
                C5922m03 c5922m03 = null;
                int iM11 = 0;
                int iM12 = 0;
                while (parcel.dataPosition() < iQ7) {
                    int i7 = parcel.readInt();
                    switch ((char) i7) {
                        case 1:
                            iM11 = AbstractC2899ah3.m(parcel, i7);
                            break;
                        case 2:
                            strF5 = AbstractC2899ah3.f(parcel, i7);
                            break;
                        case 3:
                            strF6 = AbstractC2899ah3.f(parcel, i7);
                            break;
                        case 4:
                            bArrD = AbstractC2899ah3.d(parcel, i7);
                            break;
                        case 5:
                            pointArr = (Point[]) AbstractC2899ah3.h(parcel, i7, Point.CREATOR);
                            break;
                        case 6:
                            iM12 = AbstractC2899ah3.m(parcel, i7);
                            break;
                        case 7:
                            c6994q03 = (C6994q03) AbstractC2899ah3.e(parcel, i7, C6994q03.CREATOR);
                            break;
                        case '\b':
                            c8601w03 = (C8601w03) AbstractC2899ah3.e(parcel, i7, C8601w03.CREATOR);
                            break;
                        case '\t':
                            c8869x03 = (C8869x03) AbstractC2899ah3.e(parcel, i7, C8869x03.CREATOR);
                            break;
                        case '\n':
                            c03 = (C03) AbstractC2899ah3.e(parcel, i7, C03.CREATOR);
                            break;
                        case 11:
                            b03 = (B03) AbstractC2899ah3.e(parcel, i7, B03.CREATOR);
                            break;
                        case '\f':
                            c7261r03 = (C7261r03) AbstractC2899ah3.e(parcel, i7, C7261r03.CREATOR);
                            break;
                        case TYPE_UINT32_VALUE:
                            c4316g03 = (C4316g03) AbstractC2899ah3.e(parcel, i7, C4316g03.CREATOR);
                            break;
                        case TYPE_ENUM_VALUE:
                            c5118j03 = (C5118j03) AbstractC2899ah3.e(parcel, i7, C5118j03.CREATOR);
                            break;
                        case TYPE_SFIXED32_VALUE:
                            c5922m03 = (C5922m03) AbstractC2899ah3.e(parcel, i7, C5922m03.CREATOR);
                            break;
                        default:
                            AbstractC2899ah3.p(parcel, i7);
                            break;
                    }
                }
                AbstractC2899ah3.j(parcel, iQ7);
                return new F03(iM11, strF5, strF6, bArrD, pointArr, iM12, c6994q03, c8601w03, c8869x03, c03, b03, c7261r03, c4316g03, c5118j03, c5922m03);
            case 7:
                int iQ8 = AbstractC2899ah3.q(parcel);
                PendingIntent pendingIntent = null;
                int iM13 = 0;
                int iM14 = 0;
                String strF7 = null;
                while (parcel.dataPosition() < iQ8) {
                    int i8 = parcel.readInt();
                    char c7 = (char) i8;
                    if (c7 == 1) {
                        iM13 = AbstractC2899ah3.m(parcel, i8);
                    } else if (c7 == 2) {
                        iM14 = AbstractC2899ah3.m(parcel, i8);
                    } else if (c7 == 3) {
                        pendingIntent = (PendingIntent) AbstractC2899ah3.e(parcel, i8, PendingIntent.CREATOR);
                    } else if (c7 != 4) {
                        AbstractC2899ah3.p(parcel, i8);
                    } else {
                        strF7 = AbstractC2899ah3.f(parcel, i8);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ8);
                return new VQ(iM13, iM14, pendingIntent, strF7);
            case 8:
                int iQ9 = AbstractC2899ah3.q(parcel);
                String strF8 = null;
                VQ vq = null;
                int iM15 = 0;
                PendingIntent pendingIntent2 = null;
                while (parcel.dataPosition() < iQ9) {
                    int i9 = parcel.readInt();
                    char c8 = (char) i9;
                    if (c8 == 1) {
                        iM15 = AbstractC2899ah3.m(parcel, i9);
                    } else if (c8 == 2) {
                        strF8 = AbstractC2899ah3.f(parcel, i9);
                    } else if (c8 == 3) {
                        pendingIntent2 = (PendingIntent) AbstractC2899ah3.e(parcel, i9, PendingIntent.CREATOR);
                    } else if (c8 != 4) {
                        AbstractC2899ah3.p(parcel, i9);
                    } else {
                        vq = (VQ) AbstractC2899ah3.e(parcel, i9, VQ.CREATOR);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ9);
                return new Status(iM15, strF8, pendingIntent2, vq);
            case 9:
                return new O23(parcel.readStrongBinder());
            case 10:
                int iQ10 = AbstractC2899ah3.q(parcel);
                int iM16 = 0;
                boolean zK4 = false;
                while (parcel.dataPosition() < iQ10) {
                    int i10 = parcel.readInt();
                    char c9 = (char) i10;
                    if (c9 == 1) {
                        iM16 = AbstractC2899ah3.m(parcel, i10);
                    } else if (c9 != 2) {
                        AbstractC2899ah3.p(parcel, i10);
                    } else {
                        zK4 = AbstractC2899ah3.k(parcel, i10);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ10);
                return new Q03(iM16, zK4);
            case 11:
                int iQ11 = AbstractC2899ah3.q(parcel);
                boolean zK5 = false;
                C9410z13 c9410z13 = null;
                B13 b13 = null;
                while (parcel.dataPosition() < iQ11) {
                    int i11 = parcel.readInt();
                    char c10 = (char) i11;
                    if (c10 == 1) {
                        c9410z13 = (C9410z13) AbstractC2899ah3.e(parcel, i11, C9410z13.CREATOR);
                    } else if (c10 == 2) {
                        b13 = (B13) AbstractC2899ah3.e(parcel, i11, B13.CREATOR);
                    } else if (c10 == 3) {
                        AbstractC2899ah3.k(parcel, i11);
                    } else if (c10 != 4) {
                        AbstractC2899ah3.p(parcel, i11);
                    } else {
                        zK5 = AbstractC2899ah3.k(parcel, i11);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ11);
                return new U03(c9410z13, b13, zK5);
            case 12:
                int iQ12 = AbstractC2899ah3.q(parcel);
                C8338v13 c8338v13 = null;
                while (parcel.dataPosition() < iQ12) {
                    int i12 = parcel.readInt();
                    if (((char) i12) != 1) {
                        AbstractC2899ah3.p(parcel, i12);
                    } else {
                        c8338v13 = (C8338v13) AbstractC2899ah3.e(parcel, i12, C8338v13.CREATOR);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ12);
                return new W03(c8338v13);
            case TYPE_UINT32_VALUE:
                int iQ13 = AbstractC2899ah3.q(parcel);
                String strF9 = null;
                int iM17 = 0;
                int iM18 = 0;
                int iM19 = 0;
                int iM20 = 0;
                int iM21 = 0;
                int iM22 = 0;
                boolean zK6 = false;
                while (parcel.dataPosition() < iQ13) {
                    int i13 = parcel.readInt();
                    switch ((char) i13) {
                        case 1:
                            iM17 = AbstractC2899ah3.m(parcel, i13);
                            break;
                        case 2:
                            iM18 = AbstractC2899ah3.m(parcel, i13);
                            break;
                        case 3:
                            iM19 = AbstractC2899ah3.m(parcel, i13);
                            break;
                        case 4:
                            iM20 = AbstractC2899ah3.m(parcel, i13);
                            break;
                        case 5:
                            iM21 = AbstractC2899ah3.m(parcel, i13);
                            break;
                        case 6:
                            iM22 = AbstractC2899ah3.m(parcel, i13);
                            break;
                        case 7:
                            zK6 = AbstractC2899ah3.k(parcel, i13);
                            break;
                        case '\b':
                            strF9 = AbstractC2899ah3.f(parcel, i13);
                            break;
                        default:
                            AbstractC2899ah3.p(parcel, i13);
                            break;
                    }
                }
                AbstractC2899ah3.j(parcel, iQ13);
                return new C3780e03(iM17, iM18, iM19, iM20, iM21, iM22, zK6, strF9);
            case TYPE_ENUM_VALUE:
                int iQ14 = AbstractC2899ah3.q(parcel);
                String strF10 = null;
                String strF11 = null;
                String strF12 = null;
                String strF13 = null;
                String strF14 = null;
                C3780e03 c3780e03 = null;
                C3780e03 c3780e04 = null;
                while (parcel.dataPosition() < iQ14) {
                    int i14 = parcel.readInt();
                    switch ((char) i14) {
                        case 1:
                            strF10 = AbstractC2899ah3.f(parcel, i14);
                            break;
                        case 2:
                            strF11 = AbstractC2899ah3.f(parcel, i14);
                            break;
                        case 3:
                            strF12 = AbstractC2899ah3.f(parcel, i14);
                            break;
                        case 4:
                            strF13 = AbstractC2899ah3.f(parcel, i14);
                            break;
                        case 5:
                            strF14 = AbstractC2899ah3.f(parcel, i14);
                            break;
                        case 6:
                            c3780e03 = (C3780e03) AbstractC2899ah3.e(parcel, i14, C3780e03.CREATOR);
                            break;
                        case 7:
                            c3780e04 = (C3780e03) AbstractC2899ah3.e(parcel, i14, C3780e03.CREATOR);
                            break;
                        default:
                            AbstractC2899ah3.p(parcel, i14);
                            break;
                    }
                }
                AbstractC2899ah3.j(parcel, iQ14);
                return new C4316g03(strF10, strF11, strF12, strF13, strF14, c3780e03, c3780e04);
            case TYPE_SFIXED32_VALUE:
                int iQ15 = AbstractC2899ah3.q(parcel);
                C8065u03 c8065u03 = null;
                String strF15 = null;
                String strF16 = null;
                C8601w03[] c8601w03Arr = null;
                C6994q03[] c6994q03Arr = null;
                String[] strArrG2 = null;
                C2978b03[] c2978b03Arr = null;
                while (parcel.dataPosition() < iQ15) {
                    int i15 = parcel.readInt();
                    switch ((char) i15) {
                        case 1:
                            c8065u03 = (C8065u03) AbstractC2899ah3.e(parcel, i15, C8065u03.CREATOR);
                            break;
                        case 2:
                            strF15 = AbstractC2899ah3.f(parcel, i15);
                            break;
                        case 3:
                            strF16 = AbstractC2899ah3.f(parcel, i15);
                            break;
                        case 4:
                            c8601w03Arr = (C8601w03[]) AbstractC2899ah3.h(parcel, i15, C8601w03.CREATOR);
                            break;
                        case 5:
                            c6994q03Arr = (C6994q03[]) AbstractC2899ah3.h(parcel, i15, C6994q03.CREATOR);
                            break;
                        case 6:
                            strArrG2 = AbstractC2899ah3.g(parcel, i15);
                            break;
                        case 7:
                            c2978b03Arr = (C2978b03[]) AbstractC2899ah3.h(parcel, i15, C2978b03.CREATOR);
                            break;
                        default:
                            AbstractC2899ah3.p(parcel, i15);
                            break;
                    }
                }
                AbstractC2899ah3.j(parcel, iQ15);
                return new C5118j03(c8065u03, strF15, strF16, c8601w03Arr, c6994q03Arr, strArrG2, c2978b03Arr);
            case 16:
                int iQ16 = AbstractC2899ah3.q(parcel);
                String strF17 = null;
                String strF18 = null;
                String strF19 = null;
                String strF20 = null;
                String strF21 = null;
                String strF22 = null;
                String strF23 = null;
                String strF24 = null;
                String strF25 = null;
                String strF26 = null;
                String strF27 = null;
                String strF28 = null;
                String strF29 = null;
                String strF30 = null;
                while (parcel.dataPosition() < iQ16) {
                    int i16 = parcel.readInt();
                    switch ((char) i16) {
                        case 1:
                            strF17 = AbstractC2899ah3.f(parcel, i16);
                            break;
                        case 2:
                            strF18 = AbstractC2899ah3.f(parcel, i16);
                            break;
                        case 3:
                            strF19 = AbstractC2899ah3.f(parcel, i16);
                            break;
                        case 4:
                            strF20 = AbstractC2899ah3.f(parcel, i16);
                            break;
                        case 5:
                            strF21 = AbstractC2899ah3.f(parcel, i16);
                            break;
                        case 6:
                            strF22 = AbstractC2899ah3.f(parcel, i16);
                            break;
                        case 7:
                            strF23 = AbstractC2899ah3.f(parcel, i16);
                            break;
                        case '\b':
                            strF24 = AbstractC2899ah3.f(parcel, i16);
                            break;
                        case '\t':
                            strF25 = AbstractC2899ah3.f(parcel, i16);
                            break;
                        case '\n':
                            strF26 = AbstractC2899ah3.f(parcel, i16);
                            break;
                        case 11:
                            strF27 = AbstractC2899ah3.f(parcel, i16);
                            break;
                        case '\f':
                            strF28 = AbstractC2899ah3.f(parcel, i16);
                            break;
                        case TYPE_UINT32_VALUE:
                            strF29 = AbstractC2899ah3.f(parcel, i16);
                            break;
                        case TYPE_ENUM_VALUE:
                            strF30 = AbstractC2899ah3.f(parcel, i16);
                            break;
                        default:
                            AbstractC2899ah3.p(parcel, i16);
                            break;
                    }
                }
                AbstractC2899ah3.j(parcel, iQ16);
                return new C5922m03(strF17, strF18, strF19, strF20, strF21, strF22, strF23, strF24, strF25, strF26, strF27, strF28, strF29, strF30);
            case TYPE_SINT32_VALUE:
                int iQ17 = AbstractC2899ah3.q(parcel);
                String strF31 = null;
                String strF32 = null;
                int iM23 = 0;
                String strF33 = null;
                while (parcel.dataPosition() < iQ17) {
                    int i17 = parcel.readInt();
                    char c11 = (char) i17;
                    if (c11 == 1) {
                        iM23 = AbstractC2899ah3.m(parcel, i17);
                    } else if (c11 == 2) {
                        strF31 = AbstractC2899ah3.f(parcel, i17);
                    } else if (c11 == 3) {
                        strF33 = AbstractC2899ah3.f(parcel, i17);
                    } else if (c11 != 4) {
                        AbstractC2899ah3.p(parcel, i17);
                    } else {
                        strF32 = AbstractC2899ah3.f(parcel, i17);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ17);
                return new C6994q03(iM23, strF31, strF33, strF32);
            case TYPE_SINT64_VALUE:
                int iQ18 = AbstractC2899ah3.q(parcel);
                double dL = 0.0d;
                double dL2 = 0.0d;
                while (parcel.dataPosition() < iQ18) {
                    int i18 = parcel.readInt();
                    char c12 = (char) i18;
                    if (c12 == 1) {
                        dL = AbstractC2899ah3.l(parcel, i18);
                    } else if (c12 != 2) {
                        AbstractC2899ah3.p(parcel, i18);
                    } else {
                        dL2 = AbstractC2899ah3.l(parcel, i18);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ18);
                return new C7261r03(dL, dL2);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                int iQ19 = AbstractC2899ah3.q(parcel);
                boolean zK7 = false;
                boolean zK8 = false;
                boolean zK9 = false;
                float f = 0.0f;
                byte[] bArrD2 = null;
                while (parcel.dataPosition() < iQ19) {
                    int i19 = parcel.readInt();
                    char c13 = (char) i19;
                    if (c13 == 1) {
                        zK7 = AbstractC2899ah3.k(parcel, i19);
                    } else if (c13 == 2) {
                        bArrD2 = AbstractC2899ah3.d(parcel, i19);
                    } else if (c13 == 3) {
                        zK8 = AbstractC2899ah3.k(parcel, i19);
                    } else if (c13 == 4) {
                        AbstractC2899ah3.s(parcel, i19, 4);
                        f = parcel.readFloat();
                    } else if (c13 != 5) {
                        AbstractC2899ah3.p(parcel, i19);
                    } else {
                        zK9 = AbstractC2899ah3.k(parcel, i19);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ19);
                return new C8338v13(zK7, bArrD2, zK8, f, zK9);
            case 20:
                int iQ20 = AbstractC2899ah3.q(parcel);
                int iM24 = 0;
                boolean zK10 = false;
                while (true) {
                    float[] fArr = null;
                    while (true) {
                        if (parcel.dataPosition() >= iQ20) {
                            AbstractC2899ah3.j(parcel, iQ20);
                            return new C9410z13(fArr, iM24, zK10);
                        }
                        int i20 = parcel.readInt();
                        char c14 = (char) i20;
                        if (c14 == 1) {
                            int iO = AbstractC2899ah3.o(parcel, i20);
                            int iDataPosition = parcel.dataPosition();
                            if (iO == 0) {
                            }
                            float[] fArrCreateFloatArray = parcel.createFloatArray();
                            parcel.setDataPosition(iDataPosition + iO);
                            fArr = fArrCreateFloatArray;
                            break;
                        } else if (c14 == 2) {
                            iM24 = AbstractC2899ah3.m(parcel, i20);
                        } else if (c14 != 3) {
                            AbstractC2899ah3.p(parcel, i20);
                        } else {
                            zK10 = AbstractC2899ah3.k(parcel, i20);
                        }
                    }
                }
                break;
            case 21:
                int iQ21 = AbstractC2899ah3.q(parcel);
                while (true) {
                    float[] fArr2 = null;
                    while (true) {
                        if (parcel.dataPosition() >= iQ21) {
                            AbstractC2899ah3.j(parcel, iQ21);
                            return new B13(fArr2);
                        }
                        int i21 = parcel.readInt();
                        if (((char) i21) != 1) {
                            AbstractC2899ah3.p(parcel, i21);
                        } else {
                            int iO2 = AbstractC2899ah3.o(parcel, i21);
                            int iDataPosition2 = parcel.dataPosition();
                            if (iO2 == 0) {
                            }
                            float[] fArrCreateFloatArray2 = parcel.createFloatArray();
                            parcel.setDataPosition(iDataPosition2 + iO2);
                            fArr2 = fArrCreateFloatArray2;
                        }
                        break;
                    }
                }
                break;
            case 22:
                int iQ22 = AbstractC2899ah3.q(parcel);
                String strF34 = null;
                String strF35 = null;
                String strF36 = null;
                String strF37 = null;
                String strF38 = null;
                String strF39 = null;
                String strF40 = null;
                while (parcel.dataPosition() < iQ22) {
                    int i22 = parcel.readInt();
                    switch ((char) i22) {
                        case 1:
                            strF34 = AbstractC2899ah3.f(parcel, i22);
                            break;
                        case 2:
                            strF35 = AbstractC2899ah3.f(parcel, i22);
                            break;
                        case 3:
                            strF36 = AbstractC2899ah3.f(parcel, i22);
                            break;
                        case 4:
                            strF37 = AbstractC2899ah3.f(parcel, i22);
                            break;
                        case 5:
                            strF38 = AbstractC2899ah3.f(parcel, i22);
                            break;
                        case 6:
                            strF39 = AbstractC2899ah3.f(parcel, i22);
                            break;
                        case 7:
                            strF40 = AbstractC2899ah3.f(parcel, i22);
                            break;
                        default:
                            AbstractC2899ah3.p(parcel, i22);
                            break;
                    }
                }
                AbstractC2899ah3.j(parcel, iQ22);
                return new C8065u03(strF34, strF35, strF36, strF37, strF38, strF39, strF40);
            case 23:
                int iQ23 = AbstractC2899ah3.q(parcel);
                String strF41 = null;
                int iM25 = 0;
                while (parcel.dataPosition() < iQ23) {
                    int i23 = parcel.readInt();
                    char c15 = (char) i23;
                    if (c15 == 1) {
                        iM25 = AbstractC2899ah3.m(parcel, i23);
                    } else if (c15 != 2) {
                        AbstractC2899ah3.p(parcel, i23);
                    } else {
                        strF41 = AbstractC2899ah3.f(parcel, i23);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ23);
                return new C8601w03(iM25, strF41);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                int iQ24 = AbstractC2899ah3.q(parcel);
                String strF42 = null;
                String strF43 = null;
                while (parcel.dataPosition() < iQ24) {
                    int i24 = parcel.readInt();
                    char c16 = (char) i24;
                    if (c16 == 1) {
                        strF42 = AbstractC2899ah3.f(parcel, i24);
                    } else if (c16 != 2) {
                        AbstractC2899ah3.p(parcel, i24);
                    } else {
                        strF43 = AbstractC2899ah3.f(parcel, i24);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ24);
                return new C8869x03(strF42, strF43);
            case 25:
                int iQ25 = AbstractC2899ah3.q(parcel);
                long jN2 = -1;
                int iM26 = 0;
                String strF44 = null;
                while (parcel.dataPosition() < iQ25) {
                    int i25 = parcel.readInt();
                    char c17 = (char) i25;
                    if (c17 == 1) {
                        strF44 = AbstractC2899ah3.f(parcel, i25);
                    } else if (c17 == 2) {
                        iM26 = AbstractC2899ah3.m(parcel, i25);
                    } else if (c17 != 3) {
                        AbstractC2899ah3.p(parcel, i25);
                    } else {
                        jN2 = AbstractC2899ah3.n(parcel, i25);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ25);
                return new C7958tc0(jN2, iM26, strF44);
            case 26:
                int iQ26 = AbstractC2899ah3.q(parcel);
                String strF45 = null;
                String strF46 = null;
                while (parcel.dataPosition() < iQ26) {
                    int i26 = parcel.readInt();
                    char c18 = (char) i26;
                    if (c18 == 1) {
                        strF45 = AbstractC2899ah3.f(parcel, i26);
                    } else if (c18 != 2) {
                        AbstractC2899ah3.p(parcel, i26);
                    } else {
                        strF46 = AbstractC2899ah3.f(parcel, i26);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ26);
                return new B03(strF45, strF46);
            case 27:
                int iQ27 = AbstractC2899ah3.q(parcel);
                int iM27 = 0;
                String strF47 = null;
                String strF48 = null;
                while (parcel.dataPosition() < iQ27) {
                    int i27 = parcel.readInt();
                    char c19 = (char) i27;
                    if (c19 == 1) {
                        strF47 = AbstractC2899ah3.f(parcel, i27);
                    } else if (c19 == 2) {
                        strF48 = AbstractC2899ah3.f(parcel, i27);
                    } else if (c19 != 3) {
                        AbstractC2899ah3.p(parcel, i27);
                    } else {
                        iM27 = AbstractC2899ah3.m(parcel, i27);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ27);
                return new C03(strF47, iM27, strF48);
            case 28:
                int iQ28 = AbstractC2899ah3.q(parcel);
                long jN3 = 0;
                int iM28 = 0;
                int iM29 = 0;
                int iM30 = 0;
                int iM31 = 0;
                while (parcel.dataPosition() < iQ28) {
                    int i28 = parcel.readInt();
                    char c20 = (char) i28;
                    if (c20 == 1) {
                        iM28 = AbstractC2899ah3.m(parcel, i28);
                    } else if (c20 == 2) {
                        iM29 = AbstractC2899ah3.m(parcel, i28);
                    } else if (c20 == 3) {
                        iM30 = AbstractC2899ah3.m(parcel, i28);
                    } else if (c20 == 4) {
                        iM31 = AbstractC2899ah3.m(parcel, i28);
                    } else if (c20 != 5) {
                        AbstractC2899ah3.p(parcel, i28);
                    } else {
                        jN3 = AbstractC2899ah3.n(parcel, i28);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ28);
                return new U13(iM28, iM29, iM30, iM31, jN3);
            default:
                int iQ29 = AbstractC2899ah3.q(parcel);
                String[] strArrG3 = null;
                int iM32 = 0;
                while (parcel.dataPosition() < iQ29) {
                    int i29 = parcel.readInt();
                    char c21 = (char) i29;
                    if (c21 == 2) {
                        iM32 = AbstractC2899ah3.m(parcel, i29);
                    } else if (c21 != 3) {
                        AbstractC2899ah3.p(parcel, i29);
                    } else {
                        strArrG3 = AbstractC2899ah3.g(parcel, i29);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ29);
                C5158j83 c5158j83 = new C5158j83();
                c5158j83.O = iM32;
                c5158j83.P = strArrG3;
                return c5158j83;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new C7178qg3[i];
            case 1:
                return new Wg3[i];
            case 2:
                return new MZ2[i];
            case 3:
                return new MW1[i];
            case 4:
                return new C2978b03[i];
            case 5:
                return new C3513d03[i];
            case 6:
                return new F03[i];
            case 7:
                return new VQ[i];
            case 8:
                return new Status[i];
            case 9:
                return new O23[i];
            case 10:
                return new Q03[i];
            case 11:
                return new U03[i];
            case 12:
                return new W03[i];
            case TYPE_UINT32_VALUE:
                return new C3780e03[i];
            case TYPE_ENUM_VALUE:
                return new C4316g03[i];
            case TYPE_SFIXED32_VALUE:
                return new C5118j03[i];
            case 16:
                return new C5922m03[i];
            case TYPE_SINT32_VALUE:
                return new C6994q03[i];
            case TYPE_SINT64_VALUE:
                return new C7261r03[i];
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return new C8338v13[i];
            case 20:
                return new C9410z13[i];
            case 21:
                return new B13[i];
            case 22:
                return new C8065u03[i];
            case 23:
                return new C8601w03[i];
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return new C8869x03[i];
            case 25:
                return new C7958tc0[i];
            case 26:
                return new B03[i];
            case 27:
                return new C03[i];
            case 28:
                return new U13[i];
            default:
                return new C5158j83[i];
        }
    }
}
