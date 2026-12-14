package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class Kb3 extends AbstractC8329v0 {
    public static final Parcelable.Creator<Kb3> CREATOR = new Jb3(7);
    public Me3 O;
    public String P;
    public String Q;
    public C7440rf3[] R;
    public Ed3[] S;
    public String[] T;
    public C5158j83[] U;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.d(parcel, 2, this.O, i);
        AbstractC3167bh3.e(parcel, 3, this.P);
        AbstractC3167bh3.e(parcel, 4, this.Q);
        AbstractC3167bh3.g(parcel, 5, this.R, i);
        AbstractC3167bh3.g(parcel, 6, this.S, i);
        AbstractC3167bh3.f(parcel, 7, this.T);
        AbstractC3167bh3.g(parcel, 8, this.U, i);
        AbstractC3167bh3.k(parcel, i2);
    }
}
