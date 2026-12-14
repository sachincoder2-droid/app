package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class YY2 extends AbstractC8329v0 {
    public static final Parcelable.Creator<YY2> CREATOR = new F2(17);
    public final List O;
    public final String P;

    public YY2(String str, ArrayList arrayList) {
        this.O = arrayList;
        this.P = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        List<String> list = this.O;
        if (list != null) {
            int i3 = AbstractC3167bh3.i(parcel, 1);
            parcel.writeStringList(list);
            AbstractC3167bh3.k(parcel, i3);
        }
        AbstractC3167bh3.e(parcel, 2, this.P);
        AbstractC3167bh3.k(parcel, i2);
    }
}
