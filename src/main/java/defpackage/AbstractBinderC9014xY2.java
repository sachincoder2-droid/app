package defpackage;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: xY2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC9014xY2 extends CY2 implements TY2 {
    public void d(Status status, C5043ii1 c5043ii1) {
        throw new UnsupportedOperationException();
    }

    public void e(Status status, C5578ki1 c5578ki1) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.CY2
    public final boolean f(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            Status status = (Status) IY2.a(parcel, Status.CREATOR);
            C5043ii1 c5043ii1 = (C5043ii1) IY2.a(parcel, C5043ii1.CREATOR);
            IY2.b(parcel);
            d(status, c5043ii1);
        } else {
            if (i != 2) {
                if (i == 3) {
                    IY2.b(parcel);
                    throw new UnsupportedOperationException();
                }
                if (i != 4) {
                    return false;
                }
                IY2.b(parcel);
                throw new UnsupportedOperationException();
            }
            Status status2 = (Status) IY2.a(parcel, Status.CREATOR);
            C5578ki1 c5578ki1 = (C5578ki1) IY2.a(parcel, C5578ki1.CREATOR);
            IY2.b(parcel);
            e(status2, c5578ki1);
        }
        return true;
    }
}
