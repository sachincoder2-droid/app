package defpackage;

import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: we, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C8771we extends Exception {
    public final Status O;

    /* JADX WARN: Illegal instructions before constructor call */
    public C8771we(Status status) {
        int i = status.O;
        String str = status.P;
        super(i + ": " + (str == null ? "" : str));
        this.O = status;
    }
}
