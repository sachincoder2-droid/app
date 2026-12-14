package defpackage;

import android.app.Notification;

/* JADX INFO: renamed from: Go1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0684Go1 extends P63 {
    public CharSequence P;

    @Override // defpackage.P63
    public final void q(C5410k52 c5410k52) {
        new Notification.BigTextStyle((Notification.Builder) c5410k52.P).setBigContentTitle(null).bigText(this.P);
    }

    @Override // defpackage.P63
    public final String t() {
        return "androidx.core.app.NotificationCompat$BigTextStyle";
    }
}
