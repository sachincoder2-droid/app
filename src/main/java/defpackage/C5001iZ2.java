package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* JADX INFO: renamed from: iZ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5001iZ2 extends AbstractC8329v0 {
    public static final Parcelable.Creator<C5001iZ2> CREATOR = new F2(21);
    public final int O;
    public final Account P;
    public final int Q;
    public final GoogleSignInAccount R;

    public C5001iZ2(int i, Account account, int i2, GoogleSignInAccount googleSignInAccount) {
        this.O = i;
        this.P = account;
        this.Q = i2;
        this.R = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.m(parcel, 1, 4);
        parcel.writeInt(this.O);
        AbstractC3167bh3.d(parcel, 2, this.P, i);
        AbstractC3167bh3.m(parcel, 3, 4);
        parcel.writeInt(this.Q);
        AbstractC3167bh3.d(parcel, 4, this.R, i);
        AbstractC3167bh3.k(parcel, i2);
    }
}
