package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import defpackage.HK2;
import defpackage.IK2;
import defpackage.JK2;

/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(HK2 hk2) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        JK2 jk2G = remoteActionCompat.a;
        if (hk2.e(1)) {
            jk2G = hk2.g();
        }
        remoteActionCompat.a = (IconCompat) jk2G;
        CharSequence charSequence = remoteActionCompat.b;
        if (hk2.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((IK2) hk2).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (hk2.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((IK2) hk2).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) hk2.f(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        if (hk2.e(5)) {
            z = ((IK2) hk2).e.readInt() != 0;
        }
        remoteActionCompat.e = z;
        boolean z2 = remoteActionCompat.f;
        if (hk2.e(6)) {
            z2 = ((IK2) hk2).e.readInt() != 0;
        }
        remoteActionCompat.f = z2;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, HK2 hk2) {
        hk2.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        hk2.h(1);
        hk2.i(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        hk2.h(2);
        Parcel parcel = ((IK2) hk2).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        hk2.h(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.d;
        hk2.h(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z = remoteActionCompat.e;
        hk2.h(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        hk2.h(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
