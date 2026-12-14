package defpackage;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class F2 implements Parcelable.Creator {
    public final /* synthetic */ int a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                return new G2(parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel), parcel.readInt());
            case 1:
                return new C8739wX(parcel.readInt());
            case 2:
                return new C4907iC0((IntentSender) parcel.readParcelable(IntentSender.class.getClassLoader()), (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 3:
                return new C1399Nl1(parcel);
            case 4:
                C2651Zm1 c2651Zm1 = new C2651Zm1(parcel);
                c2651Zm1.O = parcel.readInt();
                return c2651Zm1;
            case 5:
                return new ParcelImpl(parcel);
            case 6:
                return new C8054ty1(parcel.readFloat());
            case 7:
                return new C8322uy1(parcel.readInt());
            case 8:
                return new C8590vy1(parcel.readLong());
            case 9:
                int iQ = AbstractC2899ah3.q(parcel);
                Bundle bundleC = null;
                while (parcel.dataPosition() < iQ) {
                    int i = parcel.readInt();
                    if (((char) i) != 2) {
                        AbstractC2899ah3.p(parcel, i);
                    } else {
                        bundleC = AbstractC2899ah3.c(parcel, i);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ);
                return new JS1(bundleC);
            case 10:
                int iQ2 = AbstractC2899ah3.q(parcel);
                boolean zK = false;
                int iM = 0;
                while (parcel.dataPosition() < iQ2) {
                    int i2 = parcel.readInt();
                    char c = (char) i2;
                    if (c == 1) {
                        zK = AbstractC2899ah3.k(parcel, i2);
                    } else if (c != 2) {
                        AbstractC2899ah3.p(parcel, i2);
                    } else {
                        iM = AbstractC2899ah3.m(parcel, i2);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ2);
                return new C5043ii1(zK, iM);
            case 11:
                int iQ3 = AbstractC2899ah3.q(parcel);
                ArrayList arrayListI = null;
                int iM2 = 0;
                while (parcel.dataPosition() < iQ3) {
                    int i3 = parcel.readInt();
                    char c2 = (char) i3;
                    if (c2 == 1) {
                        iM2 = AbstractC2899ah3.m(parcel, i3);
                    } else if (c2 != 2) {
                        AbstractC2899ah3.p(parcel, i3);
                    } else {
                        arrayListI = AbstractC2899ah3.i(parcel, i3, C3962eg1.CREATOR);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ3);
                return new C5636kw2(iM2, arrayListI);
            case 12:
                int iQ4 = AbstractC2899ah3.q(parcel);
                PendingIntent pendingIntent = null;
                while (parcel.dataPosition() < iQ4) {
                    int i4 = parcel.readInt();
                    if (((char) i4) != 1) {
                        AbstractC2899ah3.p(parcel, i4);
                    } else {
                        pendingIntent = (PendingIntent) AbstractC2899ah3.e(parcel, i4, PendingIntent.CREATOR);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ4);
                return new C5310ji1(pendingIntent);
            case TYPE_UINT32_VALUE:
                int iQ5 = AbstractC2899ah3.q(parcel);
                Intent intent = null;
                int iM3 = 0;
                int iM4 = 0;
                while (parcel.dataPosition() < iQ5) {
                    int i5 = parcel.readInt();
                    char c3 = (char) i5;
                    if (c3 == 1) {
                        iM3 = AbstractC2899ah3.m(parcel, i5);
                    } else if (c3 == 2) {
                        iM4 = AbstractC2899ah3.m(parcel, i5);
                    } else if (c3 != 3) {
                        AbstractC2899ah3.p(parcel, i5);
                    } else {
                        intent = (Intent) AbstractC2899ah3.e(parcel, i5, Intent.CREATOR);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ5);
                return new AY2(iM3, iM4, intent);
            case TYPE_ENUM_VALUE:
                int iQ6 = AbstractC2899ah3.q(parcel);
                String strF = null;
                String strF2 = null;
                String strF3 = null;
                String strF4 = null;
                Uri uri = null;
                String strF5 = null;
                String strF6 = null;
                ArrayList arrayListI2 = null;
                String strF7 = null;
                String strF8 = null;
                long jN = 0;
                int iM5 = 0;
                while (parcel.dataPosition() < iQ6) {
                    int i6 = parcel.readInt();
                    switch ((char) i6) {
                        case 1:
                            iM5 = AbstractC2899ah3.m(parcel, i6);
                            break;
                        case 2:
                            strF = AbstractC2899ah3.f(parcel, i6);
                            break;
                        case 3:
                            strF2 = AbstractC2899ah3.f(parcel, i6);
                            break;
                        case 4:
                            strF3 = AbstractC2899ah3.f(parcel, i6);
                            break;
                        case 5:
                            strF4 = AbstractC2899ah3.f(parcel, i6);
                            break;
                        case 6:
                            uri = (Uri) AbstractC2899ah3.e(parcel, i6, Uri.CREATOR);
                            break;
                        case 7:
                            strF5 = AbstractC2899ah3.f(parcel, i6);
                            break;
                        case '\b':
                            jN = AbstractC2899ah3.n(parcel, i6);
                            break;
                        case '\t':
                            strF6 = AbstractC2899ah3.f(parcel, i6);
                            break;
                        case '\n':
                            arrayListI2 = AbstractC2899ah3.i(parcel, i6, Scope.CREATOR);
                            break;
                        case 11:
                            strF7 = AbstractC2899ah3.f(parcel, i6);
                            break;
                        case '\f':
                            strF8 = AbstractC2899ah3.f(parcel, i6);
                            break;
                        default:
                            AbstractC2899ah3.p(parcel, i6);
                            break;
                    }
                }
                AbstractC2899ah3.j(parcel, iQ6);
                return new GoogleSignInAccount(iM5, strF, strF2, strF3, strF4, uri, strF5, jN, strF6, arrayListI2, strF7, strF8);
            case TYPE_SFIXED32_VALUE:
                int iQ7 = AbstractC2899ah3.q(parcel);
                ArrayList arrayListI3 = null;
                String strF9 = null;
                boolean zK2 = false;
                String strF10 = null;
                while (parcel.dataPosition() < iQ7) {
                    int i7 = parcel.readInt();
                    char c4 = (char) i7;
                    if (c4 == 1) {
                        arrayListI3 = AbstractC2899ah3.i(parcel, i7, C7958tc0.CREATOR);
                    } else if (c4 == 2) {
                        zK2 = AbstractC2899ah3.k(parcel, i7);
                    } else if (c4 == 3) {
                        strF10 = AbstractC2899ah3.f(parcel, i7);
                    } else if (c4 != 4) {
                        AbstractC2899ah3.p(parcel, i7);
                    } else {
                        strF9 = AbstractC2899ah3.f(parcel, i7);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ7);
                return new C9039xe(arrayListI3, zK2, strF10, strF9);
            case 16:
                int iQ8 = AbstractC2899ah3.q(parcel);
                int iM6 = 0;
                boolean zK3 = false;
                while (parcel.dataPosition() < iQ8) {
                    int i8 = parcel.readInt();
                    char c5 = (char) i8;
                    if (c5 == 1) {
                        iM6 = AbstractC2899ah3.m(parcel, i8);
                    } else if (c5 != 2) {
                        AbstractC2899ah3.p(parcel, i8);
                    } else {
                        zK3 = AbstractC2899ah3.k(parcel, i8);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ8);
                return new C5578ki1(iM6, zK3);
            case TYPE_SINT32_VALUE:
                int iQ9 = AbstractC2899ah3.q(parcel);
                ArrayList<String> arrayList = null;
                String strF11 = null;
                while (parcel.dataPosition() < iQ9) {
                    int i9 = parcel.readInt();
                    char c6 = (char) i9;
                    if (c6 == 1) {
                        int iO = AbstractC2899ah3.o(parcel, i9);
                        int iDataPosition = parcel.dataPosition();
                        if (iO == 0) {
                            arrayList = null;
                        } else {
                            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                            parcel.setDataPosition(iDataPosition + iO);
                            arrayList = arrayListCreateStringArrayList;
                        }
                    } else if (c6 != 2) {
                        AbstractC2899ah3.p(parcel, i9);
                    } else {
                        strF11 = AbstractC2899ah3.f(parcel, i9);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ9);
                return new YY2(strF11, arrayList);
            case TYPE_SINT64_VALUE:
                int iQ10 = AbstractC2899ah3.q(parcel);
                C5001iZ2 c5001iZ2 = null;
                int iM7 = 0;
                while (parcel.dataPosition() < iQ10) {
                    int i10 = parcel.readInt();
                    char c7 = (char) i10;
                    if (c7 == 1) {
                        iM7 = AbstractC2899ah3.m(parcel, i10);
                    } else if (c7 != 2) {
                        AbstractC2899ah3.p(parcel, i10);
                    } else {
                        c5001iZ2 = (C5001iZ2) AbstractC2899ah3.e(parcel, i10, C5001iZ2.CREATOR);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ10);
                return new C3394cZ2(iM7, c5001iZ2);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                int iQ11 = AbstractC2899ah3.q(parcel);
                VQ vq = null;
                int iM8 = 0;
                C5535kZ2 c5535kZ2 = null;
                while (parcel.dataPosition() < iQ11) {
                    int i11 = parcel.readInt();
                    char c8 = (char) i11;
                    if (c8 == 1) {
                        iM8 = AbstractC2899ah3.m(parcel, i11);
                    } else if (c8 == 2) {
                        vq = (VQ) AbstractC2899ah3.e(parcel, i11, VQ.CREATOR);
                    } else if (c8 != 3) {
                        AbstractC2899ah3.p(parcel, i11);
                    } else {
                        c5535kZ2 = (C5535kZ2) AbstractC2899ah3.e(parcel, i11, C5535kZ2.CREATOR);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ11);
                return new C3662dZ2(iM8, vq, c5535kZ2);
            case 20:
                int iQ12 = AbstractC2899ah3.q(parcel);
                int iM9 = -1;
                int iM10 = 0;
                int iM11 = 0;
                int iM12 = 0;
                int iM13 = 0;
                String strF12 = null;
                String strF13 = null;
                long jN2 = 0;
                long jN3 = 0;
                while (parcel.dataPosition() < iQ12) {
                    int i12 = parcel.readInt();
                    switch ((char) i12) {
                        case 1:
                            iM10 = AbstractC2899ah3.m(parcel, i12);
                            break;
                        case 2:
                            iM11 = AbstractC2899ah3.m(parcel, i12);
                            break;
                        case 3:
                            iM12 = AbstractC2899ah3.m(parcel, i12);
                            break;
                        case 4:
                            jN2 = AbstractC2899ah3.n(parcel, i12);
                            break;
                        case 5:
                            jN3 = AbstractC2899ah3.n(parcel, i12);
                            break;
                        case 6:
                            strF12 = AbstractC2899ah3.f(parcel, i12);
                            break;
                        case 7:
                            strF13 = AbstractC2899ah3.f(parcel, i12);
                            break;
                        case '\b':
                            iM13 = AbstractC2899ah3.m(parcel, i12);
                            break;
                        case '\t':
                            iM9 = AbstractC2899ah3.m(parcel, i12);
                            break;
                        default:
                            AbstractC2899ah3.p(parcel, i12);
                            break;
                    }
                }
                AbstractC2899ah3.j(parcel, iQ12);
                return new C3962eg1(iM10, iM11, iM12, jN2, jN3, strF12, strF13, iM13, iM9);
            case 21:
                int iQ13 = AbstractC2899ah3.q(parcel);
                Account account = null;
                int iM14 = 0;
                int iM15 = 0;
                GoogleSignInAccount googleSignInAccount = null;
                while (parcel.dataPosition() < iQ13) {
                    int i13 = parcel.readInt();
                    char c9 = (char) i13;
                    if (c9 == 1) {
                        iM14 = AbstractC2899ah3.m(parcel, i13);
                    } else if (c9 == 2) {
                        account = (Account) AbstractC2899ah3.e(parcel, i13, Account.CREATOR);
                    } else if (c9 == 3) {
                        iM15 = AbstractC2899ah3.m(parcel, i13);
                    } else if (c9 != 4) {
                        AbstractC2899ah3.p(parcel, i13);
                    } else {
                        googleSignInAccount = (GoogleSignInAccount) AbstractC2899ah3.e(parcel, i13, GoogleSignInAccount.CREATOR);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ13);
                return new C5001iZ2(iM14, account, iM15, googleSignInAccount);
            case 22:
                int iQ14 = AbstractC2899ah3.q(parcel);
                int iM16 = 0;
                boolean zK4 = false;
                boolean zK5 = false;
                IBinder strongBinder = null;
                VQ vq2 = null;
                while (parcel.dataPosition() < iQ14) {
                    int i14 = parcel.readInt();
                    char c10 = (char) i14;
                    if (c10 == 1) {
                        iM16 = AbstractC2899ah3.m(parcel, i14);
                    } else if (c10 == 2) {
                        int iO2 = AbstractC2899ah3.o(parcel, i14);
                        int iDataPosition2 = parcel.dataPosition();
                        if (iO2 == 0) {
                            strongBinder = null;
                        } else {
                            strongBinder = parcel.readStrongBinder();
                            parcel.setDataPosition(iDataPosition2 + iO2);
                        }
                    } else if (c10 == 3) {
                        vq2 = (VQ) AbstractC2899ah3.e(parcel, i14, VQ.CREATOR);
                    } else if (c10 == 4) {
                        zK4 = AbstractC2899ah3.k(parcel, i14);
                    } else if (c10 != 5) {
                        AbstractC2899ah3.p(parcel, i14);
                    } else {
                        zK5 = AbstractC2899ah3.k(parcel, i14);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ14);
                return new C5535kZ2(iM16, strongBinder, vq2, zK4, zK5);
            case 23:
                int iQ15 = AbstractC2899ah3.q(parcel);
                String strF14 = null;
                int iM17 = 0;
                while (parcel.dataPosition() < iQ15) {
                    int i15 = parcel.readInt();
                    char c11 = (char) i15;
                    if (c11 == 1) {
                        iM17 = AbstractC2899ah3.m(parcel, i15);
                    } else if (c11 != 2) {
                        AbstractC2899ah3.p(parcel, i15);
                    } else {
                        strF14 = AbstractC2899ah3.f(parcel, i15);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ15);
                return new Scope(iM17, strF14);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                int iQ16 = AbstractC2899ah3.q(parcel);
                Intent intent2 = null;
                while (parcel.dataPosition() < iQ16) {
                    int i16 = parcel.readInt();
                    if (((char) i16) != 1) {
                        AbstractC2899ah3.p(parcel, i16);
                    } else {
                        intent2 = (Intent) AbstractC2899ah3.e(parcel, i16, Intent.CREATOR);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ16);
                return new C8679wI(intent2);
            case 25:
                int iQ17 = AbstractC2899ah3.q(parcel);
                String strF15 = null;
                String strF16 = null;
                int iM18 = 0;
                String strF17 = null;
                while (parcel.dataPosition() < iQ17) {
                    int i17 = parcel.readInt();
                    char c12 = (char) i17;
                    if (c12 == 2) {
                        iM18 = AbstractC2899ah3.m(parcel, i17);
                    } else if (c12 == 3) {
                        strF15 = AbstractC2899ah3.f(parcel, i17);
                    } else if (c12 == 4) {
                        strF17 = AbstractC2899ah3.f(parcel, i17);
                    } else if (c12 != 5) {
                        AbstractC2899ah3.p(parcel, i17);
                    } else {
                        strF16 = AbstractC2899ah3.f(parcel, i17);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ17);
                Ed3 ed3 = new Ed3();
                ed3.O = iM18;
                ed3.P = strF15;
                ed3.Q = strF17;
                ed3.R = strF16;
                return ed3;
            case 26:
                int iQ18 = AbstractC2899ah3.q(parcel);
                double dL = 0.0d;
                double dL2 = 0.0d;
                while (parcel.dataPosition() < iQ18) {
                    int i18 = parcel.readInt();
                    char c13 = (char) i18;
                    if (c13 == 2) {
                        dL = AbstractC2899ah3.l(parcel, i18);
                    } else if (c13 != 3) {
                        AbstractC2899ah3.p(parcel, i18);
                    } else {
                        dL2 = AbstractC2899ah3.l(parcel, i18);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ18);
                C4758he3 c4758he3 = new C4758he3();
                c4758he3.O = dL;
                c4758he3.P = dL2;
                return c4758he3;
            case 27:
                int iQ19 = AbstractC2899ah3.q(parcel);
                String strF18 = null;
                String strF19 = null;
                String strF20 = null;
                String strF21 = null;
                String strF22 = null;
                String strF23 = null;
                String strF24 = null;
                while (parcel.dataPosition() < iQ19) {
                    int i19 = parcel.readInt();
                    switch ((char) i19) {
                        case 2:
                            strF18 = AbstractC2899ah3.f(parcel, i19);
                            break;
                        case 3:
                            strF19 = AbstractC2899ah3.f(parcel, i19);
                            break;
                        case 4:
                            strF20 = AbstractC2899ah3.f(parcel, i19);
                            break;
                        case 5:
                            strF21 = AbstractC2899ah3.f(parcel, i19);
                            break;
                        case 6:
                            strF22 = AbstractC2899ah3.f(parcel, i19);
                            break;
                        case 7:
                            strF23 = AbstractC2899ah3.f(parcel, i19);
                            break;
                        case '\b':
                            strF24 = AbstractC2899ah3.f(parcel, i19);
                            break;
                        default:
                            AbstractC2899ah3.p(parcel, i19);
                            break;
                    }
                }
                AbstractC2899ah3.j(parcel, iQ19);
                Me3 me3 = new Me3();
                me3.O = strF18;
                me3.P = strF19;
                me3.Q = strF20;
                me3.R = strF21;
                me3.S = strF22;
                me3.T = strF23;
                me3.U = strF24;
                return me3;
            case 28:
                int iQ20 = AbstractC2899ah3.q(parcel);
                String strF25 = null;
                int iM19 = 0;
                while (parcel.dataPosition() < iQ20) {
                    int i20 = parcel.readInt();
                    char c14 = (char) i20;
                    if (c14 == 2) {
                        iM19 = AbstractC2899ah3.m(parcel, i20);
                    } else if (c14 != 3) {
                        AbstractC2899ah3.p(parcel, i20);
                    } else {
                        strF25 = AbstractC2899ah3.f(parcel, i20);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ20);
                C7440rf3 c7440rf3 = new C7440rf3();
                c7440rf3.O = iM19;
                c7440rf3.P = strF25;
                return c7440rf3;
            default:
                int iQ21 = AbstractC2899ah3.q(parcel);
                String strF26 = null;
                String strF27 = null;
                while (parcel.dataPosition() < iQ21) {
                    int i21 = parcel.readInt();
                    char c15 = (char) i21;
                    if (c15 == 2) {
                        strF26 = AbstractC2899ah3.f(parcel, i21);
                    } else if (c15 != 3) {
                        AbstractC2899ah3.p(parcel, i21);
                    } else {
                        strF27 = AbstractC2899ah3.f(parcel, i21);
                    }
                }
                AbstractC2899ah3.j(parcel, iQ21);
                Pf3 pf3 = new Pf3();
                pf3.O = strF26;
                pf3.P = strF27;
                return pf3;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new G2[i];
            case 1:
                return new C8739wX[i];
            case 2:
                return new C4907iC0[i];
            case 3:
                return new C1399Nl1[i];
            case 4:
                return new C2651Zm1[i];
            case 5:
                return new ParcelImpl[i];
            case 6:
                return new C8054ty1[i];
            case 7:
                return new C8322uy1[i];
            case 8:
                return new C8590vy1[i];
            case 9:
                return new JS1[i];
            case 10:
                return new C5043ii1[i];
            case 11:
                return new C5636kw2[i];
            case 12:
                return new C5310ji1[i];
            case TYPE_UINT32_VALUE:
                return new AY2[i];
            case TYPE_ENUM_VALUE:
                return new GoogleSignInAccount[i];
            case TYPE_SFIXED32_VALUE:
                return new C9039xe[i];
            case 16:
                return new C5578ki1[i];
            case TYPE_SINT32_VALUE:
                return new YY2[i];
            case TYPE_SINT64_VALUE:
                return new C3394cZ2[i];
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return new C3662dZ2[i];
            case 20:
                return new C3962eg1[i];
            case 21:
                return new C5001iZ2[i];
            case 22:
                return new C5535kZ2[i];
            case 23:
                return new Scope[i];
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return new C8679wI[i];
            case 25:
                return new Ed3[i];
            case 26:
                return new C4758he3[i];
            case 27:
                return new Me3[i];
            case 28:
                return new C7440rf3[i];
            default:
                return new Pf3[i];
        }
    }
}
