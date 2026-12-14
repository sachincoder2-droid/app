package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: yZ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9286yZ2 implements IInterface {
    public final IBinder a;

    public C9286yZ2(IBinder iBinder) {
        this.a = iBinder;
    }

    public final void a(L23 l23, C2330Wk0 c2330Wk0) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            parcelObtain.writeStrongBinder(l23);
            parcelObtain.writeInt(1);
            Jb3.a(c2330Wk0, parcelObtain, 0);
            this.a.transact(46, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }
}
