package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: iC0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4907iC0 implements Parcelable {
    public static final Parcelable.Creator<C4907iC0> CREATOR = new F2(2);
    public final IntentSender O;
    public final Intent P;
    public final int Q;
    public final int R;

    public C4907iC0(IntentSender intentSender, Intent intent, int i, int i2) {
        this.O = intentSender;
        this.P = intent;
        this.Q = i;
        this.R = i2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.O, i);
        parcel.writeParcelable(this.P, i);
        parcel.writeInt(this.Q);
        parcel.writeInt(this.R);
    }
}
