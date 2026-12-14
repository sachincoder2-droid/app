package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.room.MultiInstanceInvalidationService;

/* JADX INFO: renamed from: rj1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC7458rj1 extends Binder implements IInterface {
    public final /* synthetic */ MultiInstanceInvalidationService a;

    public BinderC7458rj1(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.a = multiInstanceInvalidationService;
        attachInterface(this, "androidx.room.IMultiInstanceInvalidationService");
    }

    public final void a(int i, String[] strArr) {
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.a;
        synchronized (multiInstanceInvalidationService.Q) {
            try {
                String str = (String) multiInstanceInvalidationService.P.get(Integer.valueOf(i));
                if (str == null) {
                    return;
                }
                int iBeginBroadcast = multiInstanceInvalidationService.Q.beginBroadcast();
                for (int i2 = 0; i2 < iBeginBroadcast; i2++) {
                    try {
                        Integer num = (Integer) multiInstanceInvalidationService.Q.getBroadcastCookie(i2);
                        int iIntValue = num.intValue();
                        String str2 = (String) multiInstanceInvalidationService.P.get(num);
                        if (i != iIntValue && str.equals(str2)) {
                            try {
                                ((C2166Uv0) multiInstanceInvalidationService.Q.getBroadcastItem(i2)).a(strArr);
                            } catch (RemoteException unused) {
                            }
                        }
                    } catch (Throwable th) {
                        multiInstanceInvalidationService.Q.finishBroadcast();
                        throw th;
                    }
                }
                multiInstanceInvalidationService.Q.finishBroadcast();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    public final int b(C2166Uv0 c2166Uv0, String str) {
        int i = 0;
        if (str == null) {
            return 0;
        }
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.a;
        synchronized (multiInstanceInvalidationService.Q) {
            try {
                int i2 = multiInstanceInvalidationService.O + 1;
                multiInstanceInvalidationService.O = i2;
                if (multiInstanceInvalidationService.Q.register(c2166Uv0, Integer.valueOf(i2))) {
                    multiInstanceInvalidationService.P.put(Integer.valueOf(i2), str);
                    i = i2;
                } else {
                    multiInstanceInvalidationService.O--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("androidx.room.IMultiInstanceInvalidationService");
        }
        if (i == 1598968902) {
            parcel2.writeString("androidx.room.IMultiInstanceInvalidationService");
            return true;
        }
        C2166Uv0 c2166Uv0 = null;
        if (i == 1) {
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("androidx.room.IMultiInstanceInvalidationCallback");
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof C2166Uv0)) {
                    c2166Uv0 = new C2166Uv0();
                    c2166Uv0.a = strongBinder;
                } else {
                    c2166Uv0 = (C2166Uv0) iInterfaceQueryLocalInterface;
                }
            }
            int iB = b(c2166Uv0, parcel.readString());
            parcel2.writeNoException();
            parcel2.writeInt(iB);
        } else if (i == 2) {
            IBinder strongBinder2 = parcel.readStrongBinder();
            if (strongBinder2 != null) {
                IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("androidx.room.IMultiInstanceInvalidationCallback");
                if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof C2166Uv0)) {
                    c2166Uv0 = new C2166Uv0();
                    c2166Uv0.a = strongBinder2;
                } else {
                    c2166Uv0 = (C2166Uv0) iInterfaceQueryLocalInterface2;
                }
            }
            int i3 = parcel.readInt();
            MultiInstanceInvalidationService multiInstanceInvalidationService = this.a;
            synchronized (multiInstanceInvalidationService.Q) {
                multiInstanceInvalidationService.Q.unregister(c2166Uv0);
            }
            parcel2.writeNoException();
        } else {
            if (i != 3) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            a(parcel.readInt(), parcel.createStringArray());
        }
        return true;
    }
}
