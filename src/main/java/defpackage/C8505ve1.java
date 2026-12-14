package defpackage;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

/* JADX INFO: renamed from: ve1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8505ve1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ ZoneId Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8505ve1(ZoneId zoneId, int i) {
        super(1);
        this.P = i;
        this.Q = zoneId;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        ZoneId zoneId = this.Q;
        switch (this.P) {
            case 0:
                long jLongValue = ((Number) obj).longValue();
                DateTimeFormatter dateTimeFormatter = QQ1.a;
                return Instant.ofEpochMilli(jLongValue).atZone(zoneId).toLocalDate().format(QQ1.a);
            case 1:
                long jLongValue2 = ((Number) obj).longValue();
                DateTimeFormatter dateTimeFormatter2 = QQ1.a;
                return Instant.ofEpochMilli(jLongValue2).atZone(zoneId).toLocalDate().format(QQ1.a);
            default:
                long jLongValue3 = ((Number) obj).longValue();
                DateTimeFormatter dateTimeFormatter3 = QQ1.a;
                return Instant.ofEpochMilli(jLongValue3).atZone(zoneId).toLocalDate().format(QQ1.a);
        }
    }
}
