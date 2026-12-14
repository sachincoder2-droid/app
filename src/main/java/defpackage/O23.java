package defpackage;

import android.os.IBinder;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class O23 implements Parcelable {
    public static final Parcelable.Creator<O23> CREATOR = new GZ2(9);
    public final Messenger O;

    public O23(IBinder iBinder) {
        this.O = new Messenger(iBinder);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            Messenger messenger = this.O;
            messenger.getClass();
            IBinder binder = messenger.getBinder();
            Messenger messenger2 = ((O23) obj).O;
            messenger2.getClass();
            return binder.equals(messenger2.getBinder());
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public final int hashCode() {
        Messenger messenger = this.O;
        messenger.getClass();
        return messenger.getBinder().hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Messenger messenger = this.O;
        messenger.getClass();
        parcel.writeStrongBinder(messenger.getBinder());
    }
}
