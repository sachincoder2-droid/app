package defpackage;

import android.os.Parcel;

/* JADX INFO: renamed from: nN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C6288nN extends RuntimeException {
    public /* synthetic */ C6288nN() {
    }

    public C6288nN(String str, Parcel parcel) {
        super(str + " Parcel: pos=" + parcel.dataPosition() + " size=" + parcel.dataSize());
    }

    public C6288nN(String str) {
        super(str.toString());
    }
}
