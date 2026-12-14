package defpackage;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class JY2 extends CY2 implements SY2 {
    @Override // defpackage.CY2
    public final boolean f(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 3:
                IY2.b(parcel);
                break;
            case 4:
                IY2.b(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                IY2.b(parcel);
                break;
            case 7:
                IY2.b(parcel);
                break;
            case 8:
                C3662dZ2 c3662dZ2 = (C3662dZ2) IY2.a(parcel, C3662dZ2.CREATOR);
                IY2.b(parcel);
                OY2 oy2 = (OY2) this;
                oy2.c.post(new RunnableC2218Vi0((Object) oy2, (Object) c3662dZ2, false, 17));
                break;
            case 9:
                IY2.b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
