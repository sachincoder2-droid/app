package defpackage;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: renamed from: zE0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C9468zE0 implements PJ2 {
    public static final SimpleDateFormat a;

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        a = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    @Override // defpackage.InterfaceC3540d60
    public final void a(Object obj, Object obj2) {
        ((QJ2) obj2).b(a.format((Date) obj));
    }
}
