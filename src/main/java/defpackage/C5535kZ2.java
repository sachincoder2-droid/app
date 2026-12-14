package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: kZ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5535kZ2 extends AbstractC8329v0 {
    public static final Parcelable.Creator<C5535kZ2> CREATOR = new F2(22);
    public final int O;
    public final IBinder P;
    public final VQ Q;
    public final boolean R;
    public final boolean S;

    public C5535kZ2(int i, IBinder iBinder, VQ vq, boolean z, boolean z2) {
        this.O = i;
        this.P = iBinder;
        this.Q = vq;
        this.R = z;
        this.S = z2;
    }

    public final boolean equals(Object obj) {
        Object c8259ui3;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5535kZ2)) {
            return false;
        }
        C5535kZ2 c5535kZ2 = (C5535kZ2) obj;
        if (this.Q.equals(c5535kZ2.Q)) {
            Object c8259ui4 = null;
            IBinder iBinder = this.P;
            if (iBinder == null) {
                c8259ui3 = null;
            } else {
                int i = P1.b;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                c8259ui3 = iInterfaceQueryLocalInterface instanceof InterfaceC2062Tv0 ? (InterfaceC2062Tv0) iInterfaceQueryLocalInterface : new C8259ui3(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 1);
            }
            IBinder iBinder2 = c5535kZ2.P;
            if (iBinder2 != null) {
                int i2 = P1.b;
                IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                c8259ui4 = iInterfaceQueryLocalInterface2 instanceof InterfaceC2062Tv0 ? (InterfaceC2062Tv0) iInterfaceQueryLocalInterface2 : new C8259ui3(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", 1);
            }
            if (I73.c(c8259ui3, c8259ui4)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.m(parcel, 1, 4);
        parcel.writeInt(this.O);
        IBinder iBinder = this.P;
        if (iBinder != null) {
            int i3 = AbstractC3167bh3.i(parcel, 2);
            parcel.writeStrongBinder(iBinder);
            AbstractC3167bh3.k(parcel, i3);
        }
        AbstractC3167bh3.d(parcel, 3, this.Q, i);
        AbstractC3167bh3.m(parcel, 4, 4);
        parcel.writeInt(this.R ? 1 : 0);
        AbstractC3167bh3.m(parcel, 5, 4);
        parcel.writeInt(this.S ? 1 : 0);
        AbstractC3167bh3.k(parcel, i2);
    }
}
