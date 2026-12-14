package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* JADX INFO: renamed from: Zm1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2651Zm1 extends View.BaseSavedState {
    public static final Parcelable.Creator<C2651Zm1> CREATOR = new F2(4);
    public int O;

    public final String toString() {
        StringBuilder sb = new StringBuilder("HorizontalScrollView.SavedState{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" scrollPosition=");
        return AbstractC3708dj.l(sb, this.O, "}");
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.O);
    }
}
