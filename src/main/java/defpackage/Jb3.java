package defpackage;

import android.accounts.Account;
import android.graphics.Point;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.crypto.tink.subtle.Base64;

/* JADX INFO: loaded from: classes.dex */
public final class Jb3 implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ Jb3(int i) {
        this.a = i;
    }

    public static void a(C2330Wk0 c2330Wk0, Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        int i3 = c2330Wk0.O;
        AbstractC3167bh3.m(parcel, 1, 4);
        parcel.writeInt(i3);
        AbstractC3167bh3.m(parcel, 2, 4);
        parcel.writeInt(c2330Wk0.P);
        AbstractC3167bh3.m(parcel, 3, 4);
        parcel.writeInt(c2330Wk0.Q);
        AbstractC3167bh3.e(parcel, 4, c2330Wk0.R);
        IBinder iBinder = c2330Wk0.S;
        if (iBinder != null) {
            int i4 = AbstractC3167bh3.i(parcel, 5);
            parcel.writeStrongBinder(iBinder);
            AbstractC3167bh3.k(parcel, i4);
        }
        AbstractC3167bh3.g(parcel, 6, c2330Wk0.T, i);
        AbstractC3167bh3.b(parcel, 7, c2330Wk0.U);
        AbstractC3167bh3.d(parcel, 8, c2330Wk0.V, i);
        AbstractC3167bh3.g(parcel, 10, c2330Wk0.W, i);
        AbstractC3167bh3.g(parcel, 11, c2330Wk0.X, i);
        AbstractC3167bh3.m(parcel, 12, 4);
        parcel.writeInt(c2330Wk0.Y ? 1 : 0);
        AbstractC3167bh3.m(parcel, 13, 4);
        parcel.writeInt(c2330Wk0.Z);
        boolean z = c2330Wk0.a0;
        AbstractC3167bh3.m(parcel, 14, 4);
        parcel.writeInt(z ? 1 : 0);
        AbstractC3167bh3.e(parcel, 15, c2330Wk0.b0);
        AbstractC3167bh3.k(parcel, i2);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                int iQ = AbstractC2899ah3.q(parcel);
                Bundle bundleC = null;
                C2824aR c2824aR = null;
                int iM = 0;
                C7958tc0[] c7958tc0Arr = null;
                while (parcel.dataPosition() < iQ) {
                    int i = parcel.readInt();
                    char c = (char) i;
                    if (c == 1) {
                        bundleC = AbstractC2899ah3.c(parcel, i);
                    } else if (c == 2) {
                        c7958tc0Arr = (C7958tc0[]) AbstractC2899ah3.h(parcel, i, C7958tc0.CREATOR);
                    } else if (c == 3) {
                        iM = AbstractC2899ah3.m(parcel, i);
                    } else if (c != 4) {
                        AbstractC2899ah3.p(parcel, i);
                    } else {
                        c2824aR = (C2824aR) AbstractC2899ah3.e(parcel, i, C2824aR.CREATOR);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ);
                Ha3 ha3 = new Ha3();
                ha3.O = bundleC;
                ha3.P = c7958tc0Arr;
                ha3.Q = iM;
                ha3.R = c2824aR;
                return ha3;
            case 1:
                int iQ2 = AbstractC2899ah3.q(parcel);
                MW1 mw1 = null;
                int[] iArrCreateIntArray = null;
                int[] iArrCreateIntArray2 = null;
                boolean zK = false;
                boolean zK2 = false;
                int iM2 = 0;
                while (parcel.dataPosition() < iQ2) {
                    int i2 = parcel.readInt();
                    switch ((char) i2) {
                        case 1:
                            mw1 = (MW1) AbstractC2899ah3.e(parcel, i2, MW1.CREATOR);
                            break;
                        case 2:
                            zK = AbstractC2899ah3.k(parcel, i2);
                            break;
                        case 3:
                            zK2 = AbstractC2899ah3.k(parcel, i2);
                            break;
                        case 4:
                            int iO = AbstractC2899ah3.o(parcel, i2);
                            int iDataPosition = parcel.dataPosition();
                            if (iO != 0) {
                                iArrCreateIntArray = parcel.createIntArray();
                                parcel.setDataPosition(iDataPosition + iO);
                            } else {
                                iArrCreateIntArray = null;
                            }
                            break;
                        case 5:
                            iM2 = AbstractC2899ah3.m(parcel, i2);
                            break;
                        case 6:
                            int iO2 = AbstractC2899ah3.o(parcel, i2);
                            int iDataPosition2 = parcel.dataPosition();
                            if (iO2 != 0) {
                                iArrCreateIntArray2 = parcel.createIntArray();
                                parcel.setDataPosition(iDataPosition2 + iO2);
                            } else {
                                iArrCreateIntArray2 = null;
                            }
                            break;
                        default:
                            AbstractC2899ah3.p(parcel, i2);
                            break;
                    }
                }
                AbstractC2899ah3.j(parcel, iQ2);
                return new C2824aR(mw1, zK, zK2, iArrCreateIntArray, iM2, iArrCreateIntArray2);
            case 2:
                int iQ3 = AbstractC2899ah3.q(parcel);
                Scope[] scopeArr = C2330Wk0.c0;
                Bundle bundle = new Bundle();
                C7958tc0[] c7958tc0Arr2 = C2330Wk0.d0;
                C7958tc0[] c7958tc0Arr3 = c7958tc0Arr2;
                String strF = null;
                IBinder iBinder = null;
                Account account = null;
                String strF2 = null;
                int iM3 = 0;
                int iM4 = 0;
                int iM5 = 0;
                boolean zK3 = false;
                int iM6 = 0;
                boolean zK4 = false;
                while (parcel.dataPosition() < iQ3) {
                    int i3 = parcel.readInt();
                    switch ((char) i3) {
                        case 1:
                            iM3 = AbstractC2899ah3.m(parcel, i3);
                            break;
                        case 2:
                            iM4 = AbstractC2899ah3.m(parcel, i3);
                            break;
                        case 3:
                            iM5 = AbstractC2899ah3.m(parcel, i3);
                            break;
                        case 4:
                            strF = AbstractC2899ah3.f(parcel, i3);
                            break;
                        case 5:
                            int iO3 = AbstractC2899ah3.o(parcel, i3);
                            int iDataPosition3 = parcel.dataPosition();
                            if (iO3 != 0) {
                                IBinder strongBinder = parcel.readStrongBinder();
                                parcel.setDataPosition(iDataPosition3 + iO3);
                                iBinder = strongBinder;
                            } else {
                                iBinder = null;
                            }
                            break;
                        case 6:
                            scopeArr = (Scope[]) AbstractC2899ah3.h(parcel, i3, Scope.CREATOR);
                            break;
                        case 7:
                            bundle = AbstractC2899ah3.c(parcel, i3);
                            break;
                        case '\b':
                            account = (Account) AbstractC2899ah3.e(parcel, i3, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            AbstractC2899ah3.p(parcel, i3);
                            break;
                        case '\n':
                            c7958tc0Arr2 = (C7958tc0[]) AbstractC2899ah3.h(parcel, i3, C7958tc0.CREATOR);
                            break;
                        case 11:
                            c7958tc0Arr3 = (C7958tc0[]) AbstractC2899ah3.h(parcel, i3, C7958tc0.CREATOR);
                            break;
                        case '\f':
                            zK3 = AbstractC2899ah3.k(parcel, i3);
                            break;
                        case TYPE_UINT32_VALUE:
                            iM6 = AbstractC2899ah3.m(parcel, i3);
                            break;
                        case TYPE_ENUM_VALUE:
                            zK4 = AbstractC2899ah3.k(parcel, i3);
                            break;
                        case TYPE_SFIXED32_VALUE:
                            strF2 = AbstractC2899ah3.f(parcel, i3);
                            break;
                    }
                }
                AbstractC2899ah3.j(parcel, iQ3);
                return new C2330Wk0(iM3, iM4, iM5, strF, iBinder, scopeArr, bundle, account, c7958tc0Arr2, c7958tc0Arr3, zK3, iM6, zK4, strF2);
            case 3:
                int iQ4 = AbstractC2899ah3.q(parcel);
                double dL = 0.0d;
                int iM7 = 0;
                boolean zK5 = false;
                String strF3 = null;
                String strF4 = null;
                Point[] pointArr = null;
                Ed3 ed3 = null;
                C7440rf3 c7440rf3 = null;
                Pf3 pf3 = null;
                Wg3 wg3 = null;
                byte[] bArrD = null;
                C4758he3 c4758he3 = null;
                C7178qg3 c7178qg3 = null;
                Ia3 ia3 = null;
                Kb3 kb3 = null;
                Mc3 mc3 = null;
                int iM8 = 0;
                while (parcel.dataPosition() < iQ4) {
                    int i4 = parcel.readInt();
                    Wg3 wg4 = wg3;
                    switch ((char) i4) {
                        case 2:
                            iM7 = AbstractC2899ah3.m(parcel, i4);
                            break;
                        case 3:
                            strF3 = AbstractC2899ah3.f(parcel, i4);
                            break;
                        case 4:
                            strF4 = AbstractC2899ah3.f(parcel, i4);
                            break;
                        case 5:
                            iM8 = AbstractC2899ah3.m(parcel, i4);
                            break;
                        case 6:
                            pointArr = (Point[]) AbstractC2899ah3.h(parcel, i4, Point.CREATOR);
                            break;
                        case 7:
                            ed3 = (Ed3) AbstractC2899ah3.e(parcel, i4, Ed3.CREATOR);
                            break;
                        case '\b':
                            c7440rf3 = (C7440rf3) AbstractC2899ah3.e(parcel, i4, C7440rf3.CREATOR);
                            break;
                        case '\t':
                            pf3 = (Pf3) AbstractC2899ah3.e(parcel, i4, Pf3.CREATOR);
                            break;
                        case '\n':
                            wg3 = (Wg3) AbstractC2899ah3.e(parcel, i4, Wg3.CREATOR);
                            continue;
                        case 11:
                            c7178qg3 = (C7178qg3) AbstractC2899ah3.e(parcel, i4, C7178qg3.CREATOR);
                            break;
                        case '\f':
                            c4758he3 = (C4758he3) AbstractC2899ah3.e(parcel, i4, C4758he3.CREATOR);
                            break;
                        case TYPE_UINT32_VALUE:
                            ia3 = (Ia3) AbstractC2899ah3.e(parcel, i4, Ia3.CREATOR);
                            break;
                        case TYPE_ENUM_VALUE:
                            kb3 = (Kb3) AbstractC2899ah3.e(parcel, i4, Kb3.CREATOR);
                            break;
                        case TYPE_SFIXED32_VALUE:
                            mc3 = (Mc3) AbstractC2899ah3.e(parcel, i4, Mc3.CREATOR);
                            break;
                        case 16:
                            bArrD = AbstractC2899ah3.d(parcel, i4);
                            break;
                        case TYPE_SINT32_VALUE:
                            zK5 = AbstractC2899ah3.k(parcel, i4);
                            break;
                        case TYPE_SINT64_VALUE:
                            dL = AbstractC2899ah3.l(parcel, i4);
                            break;
                        default:
                            AbstractC2899ah3.p(parcel, i4);
                            break;
                    }
                    wg3 = wg4;
                }
                AbstractC2899ah3.j(parcel, iQ4);
                C9326yh3 c9326yh3 = new C9326yh3();
                c9326yh3.O = iM7;
                c9326yh3.P = strF3;
                c9326yh3.c0 = bArrD;
                c9326yh3.Q = strF4;
                c9326yh3.R = iM8;
                c9326yh3.S = pointArr;
                c9326yh3.d0 = zK5;
                c9326yh3.e0 = dL;
                c9326yh3.T = ed3;
                c9326yh3.U = c7440rf3;
                c9326yh3.V = pf3;
                c9326yh3.W = wg3;
                c9326yh3.X = c7178qg3;
                c9326yh3.Y = c4758he3;
                c9326yh3.Z = ia3;
                c9326yh3.a0 = kb3;
                c9326yh3.b0 = mc3;
                return c9326yh3;
            case 4:
                int iQ5 = AbstractC2899ah3.q(parcel);
                String strF5 = null;
                int iM9 = 0;
                int iM10 = 0;
                int iM11 = 0;
                int iM12 = 0;
                int iM13 = 0;
                int iM14 = 0;
                boolean zK6 = false;
                while (parcel.dataPosition() < iQ5) {
                    int i5 = parcel.readInt();
                    switch ((char) i5) {
                        case 2:
                            iM9 = AbstractC2899ah3.m(parcel, i5);
                            break;
                        case 3:
                            iM10 = AbstractC2899ah3.m(parcel, i5);
                            break;
                        case 4:
                            iM11 = AbstractC2899ah3.m(parcel, i5);
                            break;
                        case 5:
                            iM12 = AbstractC2899ah3.m(parcel, i5);
                            break;
                        case 6:
                            iM13 = AbstractC2899ah3.m(parcel, i5);
                            break;
                        case 7:
                            iM14 = AbstractC2899ah3.m(parcel, i5);
                            break;
                        case '\b':
                            zK6 = AbstractC2899ah3.k(parcel, i5);
                            break;
                        case '\t':
                            strF5 = AbstractC2899ah3.f(parcel, i5);
                            break;
                        default:
                            AbstractC2899ah3.p(parcel, i5);
                            break;
                    }
                }
                AbstractC2899ah3.j(parcel, iQ5);
                C7039q93 c7039q93 = new C7039q93();
                c7039q93.O = iM9;
                c7039q93.P = iM10;
                c7039q93.Q = iM11;
                c7039q93.R = iM12;
                c7039q93.S = iM13;
                c7039q93.T = iM14;
                c7039q93.U = zK6;
                c7039q93.V = strF5;
                return c7039q93;
            case 5:
                int iQ6 = AbstractC2899ah3.q(parcel);
                String strF6 = null;
                String strF7 = null;
                String strF8 = null;
                String strF9 = null;
                String strF10 = null;
                C7039q93 c7039q94 = null;
                C7039q93 c7039q95 = null;
                while (parcel.dataPosition() < iQ6) {
                    int i6 = parcel.readInt();
                    switch ((char) i6) {
                        case 2:
                            strF6 = AbstractC2899ah3.f(parcel, i6);
                            break;
                        case 3:
                            strF7 = AbstractC2899ah3.f(parcel, i6);
                            break;
                        case 4:
                            strF8 = AbstractC2899ah3.f(parcel, i6);
                            break;
                        case 5:
                            strF9 = AbstractC2899ah3.f(parcel, i6);
                            break;
                        case 6:
                            strF10 = AbstractC2899ah3.f(parcel, i6);
                            break;
                        case 7:
                            c7039q94 = (C7039q93) AbstractC2899ah3.e(parcel, i6, C7039q93.CREATOR);
                            break;
                        case '\b':
                            c7039q95 = (C7039q93) AbstractC2899ah3.e(parcel, i6, C7039q93.CREATOR);
                            break;
                        default:
                            AbstractC2899ah3.p(parcel, i6);
                            break;
                    }
                }
                AbstractC2899ah3.j(parcel, iQ6);
                Ia3 ia4 = new Ia3();
                ia4.O = strF6;
                ia4.P = strF7;
                ia4.Q = strF8;
                ia4.R = strF9;
                ia4.S = strF10;
                ia4.T = c7039q94;
                ia4.U = c7039q95;
                return ia4;
            case 6:
                int iQ7 = AbstractC2899ah3.q(parcel);
                String[] strArrG = null;
                int iM15 = 0;
                while (parcel.dataPosition() < iQ7) {
                    int i7 = parcel.readInt();
                    char c2 = (char) i7;
                    if (c2 == 1) {
                        iM15 = AbstractC2899ah3.m(parcel, i7);
                    } else if (c2 != 2) {
                        AbstractC2899ah3.p(parcel, i7);
                    } else {
                        strArrG = AbstractC2899ah3.g(parcel, i7);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ7);
                return new Li3(iM15, strArrG);
            case 7:
                int iQ8 = AbstractC2899ah3.q(parcel);
                Me3 me3 = null;
                String strF11 = null;
                String strF12 = null;
                C7440rf3[] c7440rf3Arr = null;
                Ed3[] ed3Arr = null;
                String[] strArrG2 = null;
                C5158j83[] c5158j83Arr = null;
                while (parcel.dataPosition() < iQ8) {
                    int i8 = parcel.readInt();
                    switch ((char) i8) {
                        case 2:
                            me3 = (Me3) AbstractC2899ah3.e(parcel, i8, Me3.CREATOR);
                            break;
                        case 3:
                            strF11 = AbstractC2899ah3.f(parcel, i8);
                            break;
                        case 4:
                            strF12 = AbstractC2899ah3.f(parcel, i8);
                            break;
                        case 5:
                            c7440rf3Arr = (C7440rf3[]) AbstractC2899ah3.h(parcel, i8, C7440rf3.CREATOR);
                            break;
                        case 6:
                            ed3Arr = (Ed3[]) AbstractC2899ah3.h(parcel, i8, Ed3.CREATOR);
                            break;
                        case 7:
                            strArrG2 = AbstractC2899ah3.g(parcel, i8);
                            break;
                        case '\b':
                            c5158j83Arr = (C5158j83[]) AbstractC2899ah3.h(parcel, i8, C5158j83.CREATOR);
                            break;
                        default:
                            AbstractC2899ah3.p(parcel, i8);
                            break;
                    }
                }
                AbstractC2899ah3.j(parcel, iQ8);
                Kb3 kb4 = new Kb3();
                kb4.O = me3;
                kb4.P = strF11;
                kb4.Q = strF12;
                kb4.R = c7440rf3Arr;
                kb4.S = ed3Arr;
                kb4.T = strArrG2;
                kb4.U = c5158j83Arr;
                return kb4;
            case 8:
                int iQ9 = AbstractC2899ah3.q(parcel);
                String strF13 = null;
                String strF14 = null;
                byte[] bArrD2 = null;
                Point[] pointArr2 = null;
                Qi3 qi3 = null;
                Ti3 ti3 = null;
                Ui3 ui3 = null;
                Xi3 xi3 = null;
                Vi3 vi3 = null;
                Ri3 ri3 = null;
                Ni3 ni3 = null;
                Oi3 oi3 = null;
                Pi3 pi3 = null;
                int iM16 = 0;
                int iM17 = 0;
                while (parcel.dataPosition() < iQ9) {
                    int i9 = parcel.readInt();
                    switch ((char) i9) {
                        case 1:
                            iM16 = AbstractC2899ah3.m(parcel, i9);
                            break;
                        case 2:
                            strF13 = AbstractC2899ah3.f(parcel, i9);
                            break;
                        case 3:
                            strF14 = AbstractC2899ah3.f(parcel, i9);
                            break;
                        case 4:
                            bArrD2 = AbstractC2899ah3.d(parcel, i9);
                            break;
                        case 5:
                            pointArr2 = (Point[]) AbstractC2899ah3.h(parcel, i9, Point.CREATOR);
                            break;
                        case 6:
                            iM17 = AbstractC2899ah3.m(parcel, i9);
                            break;
                        case 7:
                            qi3 = (Qi3) AbstractC2899ah3.e(parcel, i9, Qi3.CREATOR);
                            break;
                        case '\b':
                            ti3 = (Ti3) AbstractC2899ah3.e(parcel, i9, Ti3.CREATOR);
                            break;
                        case '\t':
                            ui3 = (Ui3) AbstractC2899ah3.e(parcel, i9, Ui3.CREATOR);
                            break;
                        case '\n':
                            xi3 = (Xi3) AbstractC2899ah3.e(parcel, i9, Xi3.CREATOR);
                            break;
                        case 11:
                            vi3 = (Vi3) AbstractC2899ah3.e(parcel, i9, Vi3.CREATOR);
                            break;
                        case '\f':
                            ri3 = (Ri3) AbstractC2899ah3.e(parcel, i9, Ri3.CREATOR);
                            break;
                        case TYPE_UINT32_VALUE:
                            ni3 = (Ni3) AbstractC2899ah3.e(parcel, i9, Ni3.CREATOR);
                            break;
                        case TYPE_ENUM_VALUE:
                            oi3 = (Oi3) AbstractC2899ah3.e(parcel, i9, Oi3.CREATOR);
                            break;
                        case TYPE_SFIXED32_VALUE:
                            pi3 = (Pi3) AbstractC2899ah3.e(parcel, i9, Pi3.CREATOR);
                            break;
                        default:
                            AbstractC2899ah3.p(parcel, i9);
                            break;
                    }
                }
                AbstractC2899ah3.j(parcel, iQ9);
                return new Yi3(iM16, strF13, strF14, bArrD2, pointArr2, iM17, qi3, ti3, ui3, xi3, vi3, ri3, ni3, oi3, pi3);
            case 9:
                int iQ10 = AbstractC2899ah3.q(parcel);
                String strF15 = null;
                int iM18 = 0;
                int iM19 = 0;
                int iM20 = 0;
                int iM21 = 0;
                int iM22 = 0;
                int iM23 = 0;
                boolean zK7 = false;
                while (parcel.dataPosition() < iQ10) {
                    int i10 = parcel.readInt();
                    switch ((char) i10) {
                        case 1:
                            iM18 = AbstractC2899ah3.m(parcel, i10);
                            break;
                        case 2:
                            iM19 = AbstractC2899ah3.m(parcel, i10);
                            break;
                        case 3:
                            iM20 = AbstractC2899ah3.m(parcel, i10);
                            break;
                        case 4:
                            iM21 = AbstractC2899ah3.m(parcel, i10);
                            break;
                        case 5:
                            iM22 = AbstractC2899ah3.m(parcel, i10);
                            break;
                        case 6:
                            iM23 = AbstractC2899ah3.m(parcel, i10);
                            break;
                        case 7:
                            zK7 = AbstractC2899ah3.k(parcel, i10);
                            break;
                        case '\b':
                            strF15 = AbstractC2899ah3.f(parcel, i10);
                            break;
                        default:
                            AbstractC2899ah3.p(parcel, i10);
                            break;
                    }
                }
                AbstractC2899ah3.j(parcel, iQ10);
                return new Mi3(iM18, iM19, iM20, iM21, iM22, iM23, zK7, strF15);
            case 10:
                int iQ11 = AbstractC2899ah3.q(parcel);
                String strF16 = null;
                String strF17 = null;
                String strF18 = null;
                String strF19 = null;
                String strF20 = null;
                Mi3 mi3 = null;
                Mi3 mi4 = null;
                while (parcel.dataPosition() < iQ11) {
                    int i11 = parcel.readInt();
                    switch ((char) i11) {
                        case 1:
                            strF16 = AbstractC2899ah3.f(parcel, i11);
                            break;
                        case 2:
                            strF17 = AbstractC2899ah3.f(parcel, i11);
                            break;
                        case 3:
                            strF18 = AbstractC2899ah3.f(parcel, i11);
                            break;
                        case 4:
                            strF19 = AbstractC2899ah3.f(parcel, i11);
                            break;
                        case 5:
                            strF20 = AbstractC2899ah3.f(parcel, i11);
                            break;
                        case 6:
                            mi3 = (Mi3) AbstractC2899ah3.e(parcel, i11, Mi3.CREATOR);
                            break;
                        case 7:
                            mi4 = (Mi3) AbstractC2899ah3.e(parcel, i11, Mi3.CREATOR);
                            break;
                        default:
                            AbstractC2899ah3.p(parcel, i11);
                            break;
                    }
                }
                AbstractC2899ah3.j(parcel, iQ11);
                return new Ni3(strF16, strF17, strF18, strF19, strF20, mi3, mi4);
            case 11:
                int iQ12 = AbstractC2899ah3.q(parcel);
                Si3 si3 = null;
                String strF21 = null;
                String strF22 = null;
                Ti3[] ti3Arr = null;
                Qi3[] qi3Arr = null;
                String[] strArrG3 = null;
                Li3[] li3Arr = null;
                while (parcel.dataPosition() < iQ12) {
                    int i12 = parcel.readInt();
                    switch ((char) i12) {
                        case 1:
                            si3 = (Si3) AbstractC2899ah3.e(parcel, i12, Si3.CREATOR);
                            break;
                        case 2:
                            strF21 = AbstractC2899ah3.f(parcel, i12);
                            break;
                        case 3:
                            strF22 = AbstractC2899ah3.f(parcel, i12);
                            break;
                        case 4:
                            ti3Arr = (Ti3[]) AbstractC2899ah3.h(parcel, i12, Ti3.CREATOR);
                            break;
                        case 5:
                            qi3Arr = (Qi3[]) AbstractC2899ah3.h(parcel, i12, Qi3.CREATOR);
                            break;
                        case 6:
                            strArrG3 = AbstractC2899ah3.g(parcel, i12);
                            break;
                        case 7:
                            li3Arr = (Li3[]) AbstractC2899ah3.h(parcel, i12, Li3.CREATOR);
                            break;
                        default:
                            AbstractC2899ah3.p(parcel, i12);
                            break;
                    }
                }
                AbstractC2899ah3.j(parcel, iQ12);
                return new Oi3(si3, strF21, strF22, ti3Arr, qi3Arr, strArrG3, li3Arr);
            case 12:
                int iQ13 = AbstractC2899ah3.q(parcel);
                String strF23 = null;
                String strF24 = null;
                String strF25 = null;
                String strF26 = null;
                String strF27 = null;
                String strF28 = null;
                String strF29 = null;
                String strF30 = null;
                String strF31 = null;
                String strF32 = null;
                String strF33 = null;
                String strF34 = null;
                String strF35 = null;
                String strF36 = null;
                while (parcel.dataPosition() < iQ13) {
                    int i13 = parcel.readInt();
                    switch ((char) i13) {
                        case 1:
                            strF23 = AbstractC2899ah3.f(parcel, i13);
                            break;
                        case 2:
                            strF24 = AbstractC2899ah3.f(parcel, i13);
                            break;
                        case 3:
                            strF25 = AbstractC2899ah3.f(parcel, i13);
                            break;
                        case 4:
                            strF26 = AbstractC2899ah3.f(parcel, i13);
                            break;
                        case 5:
                            strF27 = AbstractC2899ah3.f(parcel, i13);
                            break;
                        case 6:
                            strF28 = AbstractC2899ah3.f(parcel, i13);
                            break;
                        case 7:
                            strF29 = AbstractC2899ah3.f(parcel, i13);
                            break;
                        case '\b':
                            strF30 = AbstractC2899ah3.f(parcel, i13);
                            break;
                        case '\t':
                            strF31 = AbstractC2899ah3.f(parcel, i13);
                            break;
                        case '\n':
                            strF32 = AbstractC2899ah3.f(parcel, i13);
                            break;
                        case 11:
                            strF33 = AbstractC2899ah3.f(parcel, i13);
                            break;
                        case '\f':
                            strF34 = AbstractC2899ah3.f(parcel, i13);
                            break;
                        case TYPE_UINT32_VALUE:
                            strF35 = AbstractC2899ah3.f(parcel, i13);
                            break;
                        case TYPE_ENUM_VALUE:
                            strF36 = AbstractC2899ah3.f(parcel, i13);
                            break;
                        default:
                            AbstractC2899ah3.p(parcel, i13);
                            break;
                    }
                }
                AbstractC2899ah3.j(parcel, iQ13);
                return new Pi3(strF23, strF24, strF25, strF26, strF27, strF28, strF29, strF30, strF31, strF32, strF33, strF34, strF35, strF36);
            case TYPE_UINT32_VALUE:
                int iQ14 = AbstractC2899ah3.q(parcel);
                String strF37 = null;
                String strF38 = null;
                int iM24 = 0;
                String strF39 = null;
                while (parcel.dataPosition() < iQ14) {
                    int i14 = parcel.readInt();
                    char c3 = (char) i14;
                    if (c3 == 1) {
                        iM24 = AbstractC2899ah3.m(parcel, i14);
                    } else if (c3 == 2) {
                        strF37 = AbstractC2899ah3.f(parcel, i14);
                    } else if (c3 == 3) {
                        strF39 = AbstractC2899ah3.f(parcel, i14);
                    } else if (c3 != 4) {
                        AbstractC2899ah3.p(parcel, i14);
                    } else {
                        strF38 = AbstractC2899ah3.f(parcel, i14);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ14);
                return new Qi3(iM24, strF37, strF39, strF38);
            case TYPE_ENUM_VALUE:
                int iQ15 = AbstractC2899ah3.q(parcel);
                double dL2 = 0.0d;
                double dL3 = 0.0d;
                while (parcel.dataPosition() < iQ15) {
                    int i15 = parcel.readInt();
                    char c4 = (char) i15;
                    if (c4 == 1) {
                        dL2 = AbstractC2899ah3.l(parcel, i15);
                    } else if (c4 != 2) {
                        AbstractC2899ah3.p(parcel, i15);
                    } else {
                        dL3 = AbstractC2899ah3.l(parcel, i15);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ15);
                return new Ri3(dL2, dL3);
            case TYPE_SFIXED32_VALUE:
                int iQ16 = AbstractC2899ah3.q(parcel);
                String strF40 = null;
                String strF41 = null;
                String strF42 = null;
                String strF43 = null;
                String strF44 = null;
                String strF45 = null;
                String strF46 = null;
                while (parcel.dataPosition() < iQ16) {
                    int i16 = parcel.readInt();
                    switch ((char) i16) {
                        case 1:
                            strF40 = AbstractC2899ah3.f(parcel, i16);
                            break;
                        case 2:
                            strF41 = AbstractC2899ah3.f(parcel, i16);
                            break;
                        case 3:
                            strF42 = AbstractC2899ah3.f(parcel, i16);
                            break;
                        case 4:
                            strF43 = AbstractC2899ah3.f(parcel, i16);
                            break;
                        case 5:
                            strF44 = AbstractC2899ah3.f(parcel, i16);
                            break;
                        case 6:
                            strF45 = AbstractC2899ah3.f(parcel, i16);
                            break;
                        case 7:
                            strF46 = AbstractC2899ah3.f(parcel, i16);
                            break;
                        default:
                            AbstractC2899ah3.p(parcel, i16);
                            break;
                    }
                }
                AbstractC2899ah3.j(parcel, iQ16);
                return new Si3(strF40, strF41, strF42, strF43, strF44, strF45, strF46);
            case 16:
                int iQ17 = AbstractC2899ah3.q(parcel);
                String strF47 = null;
                int iM25 = 0;
                while (parcel.dataPosition() < iQ17) {
                    int i17 = parcel.readInt();
                    char c5 = (char) i17;
                    if (c5 == 1) {
                        iM25 = AbstractC2899ah3.m(parcel, i17);
                    } else if (c5 != 2) {
                        AbstractC2899ah3.p(parcel, i17);
                    } else {
                        strF47 = AbstractC2899ah3.f(parcel, i17);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ17);
                return new Ti3(iM25, strF47);
            case TYPE_SINT32_VALUE:
                int iQ18 = AbstractC2899ah3.q(parcel);
                String strF48 = null;
                String strF49 = null;
                while (parcel.dataPosition() < iQ18) {
                    int i18 = parcel.readInt();
                    char c6 = (char) i18;
                    if (c6 == 1) {
                        strF48 = AbstractC2899ah3.f(parcel, i18);
                    } else if (c6 != 2) {
                        AbstractC2899ah3.p(parcel, i18);
                    } else {
                        strF49 = AbstractC2899ah3.f(parcel, i18);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ18);
                return new Ui3(strF48, strF49);
            case TYPE_SINT64_VALUE:
                int iQ19 = AbstractC2899ah3.q(parcel);
                String strF50 = null;
                String strF51 = null;
                while (parcel.dataPosition() < iQ19) {
                    int i19 = parcel.readInt();
                    char c7 = (char) i19;
                    if (c7 == 1) {
                        strF50 = AbstractC2899ah3.f(parcel, i19);
                    } else if (c7 != 2) {
                        AbstractC2899ah3.p(parcel, i19);
                    } else {
                        strF51 = AbstractC2899ah3.f(parcel, i19);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ19);
                return new Vi3(strF50, strF51);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                int iQ20 = AbstractC2899ah3.q(parcel);
                int iM26 = 0;
                String strF52 = null;
                String strF53 = null;
                while (parcel.dataPosition() < iQ20) {
                    int i20 = parcel.readInt();
                    char c8 = (char) i20;
                    if (c8 == 1) {
                        strF52 = AbstractC2899ah3.f(parcel, i20);
                    } else if (c8 == 2) {
                        strF53 = AbstractC2899ah3.f(parcel, i20);
                    } else if (c8 != 3) {
                        AbstractC2899ah3.p(parcel, i20);
                    } else {
                        iM26 = AbstractC2899ah3.m(parcel, i20);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ20);
                return new Xi3(strF52, iM26, strF53);
            default:
                int iQ21 = AbstractC2899ah3.q(parcel);
                String strF54 = null;
                String strF55 = null;
                String strF56 = null;
                String strF57 = null;
                String strF58 = null;
                String strF59 = null;
                String strF60 = null;
                String strF61 = null;
                String strF62 = null;
                String strF63 = null;
                String strF64 = null;
                String strF65 = null;
                String strF66 = null;
                String strF67 = null;
                while (parcel.dataPosition() < iQ21) {
                    int i21 = parcel.readInt();
                    String str = strF66;
                    switch ((char) i21) {
                        case 2:
                            strF54 = AbstractC2899ah3.f(parcel, i21);
                            break;
                        case 3:
                            strF55 = AbstractC2899ah3.f(parcel, i21);
                            break;
                        case 4:
                            strF56 = AbstractC2899ah3.f(parcel, i21);
                            break;
                        case 5:
                            strF57 = AbstractC2899ah3.f(parcel, i21);
                            break;
                        case 6:
                            strF58 = AbstractC2899ah3.f(parcel, i21);
                            break;
                        case 7:
                            strF59 = AbstractC2899ah3.f(parcel, i21);
                            break;
                        case '\b':
                            strF60 = AbstractC2899ah3.f(parcel, i21);
                            break;
                        case '\t':
                            strF61 = AbstractC2899ah3.f(parcel, i21);
                            break;
                        case '\n':
                            strF62 = AbstractC2899ah3.f(parcel, i21);
                            break;
                        case 11:
                            strF63 = AbstractC2899ah3.f(parcel, i21);
                            break;
                        case '\f':
                            strF64 = AbstractC2899ah3.f(parcel, i21);
                            break;
                        case TYPE_UINT32_VALUE:
                            strF65 = AbstractC2899ah3.f(parcel, i21);
                            break;
                        case TYPE_ENUM_VALUE:
                            strF66 = AbstractC2899ah3.f(parcel, i21);
                            continue;
                        case TYPE_SFIXED32_VALUE:
                            strF67 = AbstractC2899ah3.f(parcel, i21);
                            break;
                        default:
                            AbstractC2899ah3.p(parcel, i21);
                            break;
                    }
                    strF66 = str;
                }
                AbstractC2899ah3.j(parcel, iQ21);
                Mc3 mc4 = new Mc3();
                mc4.O = strF54;
                mc4.P = strF55;
                mc4.Q = strF56;
                mc4.R = strF57;
                mc4.S = strF58;
                mc4.T = strF59;
                mc4.U = strF60;
                mc4.V = strF61;
                mc4.W = strF62;
                mc4.X = strF63;
                mc4.Y = strF64;
                mc4.Z = strF65;
                mc4.a0 = strF66;
                mc4.b0 = strF67;
                return mc4;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new Ha3[i];
            case 1:
                return new C2824aR[i];
            case 2:
                return new C2330Wk0[i];
            case 3:
                return new C9326yh3[i];
            case 4:
                return new C7039q93[i];
            case 5:
                return new Ia3[i];
            case 6:
                return new Li3[i];
            case 7:
                return new Kb3[i];
            case 8:
                return new Yi3[i];
            case 9:
                return new Mi3[i];
            case 10:
                return new Ni3[i];
            case 11:
                return new Oi3[i];
            case 12:
                return new Pi3[i];
            case TYPE_UINT32_VALUE:
                return new Qi3[i];
            case TYPE_ENUM_VALUE:
                return new Ri3[i];
            case TYPE_SFIXED32_VALUE:
                return new Si3[i];
            case 16:
                return new Ti3[i];
            case TYPE_SINT32_VALUE:
                return new Ui3[i];
            case TYPE_SINT64_VALUE:
                return new Vi3[i];
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return new Xi3[i];
            default:
                return new Mc3[i];
        }
    }
}
