package defpackage;

import android.app.Notification;

/* JADX INFO: renamed from: Yg0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2522Yg0 {
    public final int a;
    public final int b;
    public final Notification c;

    public C2522Yg0(int i, Notification notification, int i2) {
        this.a = i;
        this.c = notification;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2522Yg0.class != obj.getClass()) {
            return false;
        }
        C2522Yg0 c2522Yg0 = (C2522Yg0) obj;
        if (this.a == c2522Yg0.a && this.b == c2522Yg0.b) {
            return this.c.equals(c2522Yg0.c);
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + (((this.a * 31) + this.b) * 31);
    }

    public final String toString() {
        return "ForegroundInfo{mNotificationId=" + this.a + ", mForegroundServiceType=" + this.b + ", mNotification=" + this.c + '}';
    }
}
