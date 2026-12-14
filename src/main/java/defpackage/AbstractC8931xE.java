package defpackage;

import android.content.Context;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: xE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8931xE {
    public static final C9126xy1 a = T03.h(null, H53.Y);
    public static final List b = AbstractC6820pM.i(new C8395vE(Qh3.d(4292457084L), Qh3.d(4285219366L), Qh3.d(4285219366L), Qh3.d(4293513123L), Qh3.b(1191182336), Qh3.b(1509949439)), new C8395vE(Qh3.d(4293848786L), Qh3.d(4285961814L), Qh3.d(4285961814L), Qh3.d(4293848786L), Qh3.b(855638016), Qh3.b(1073741824)), new C8395vE(Qh3.d(4292732659L), Qh3.d(4284121272L), Qh3.d(4284121272L), Qh3.d(4292732659L), Qh3.b(855638016), Qh3.b(1073741824)));
    public static final C8322uy1 c = R03.d(1);
    public static final C8322uy1 d = R03.d(1);
    public static final AtomicBoolean e = new AtomicBoolean(false);
    public static final C3639dU f = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));

    public static void a(Context context) {
        if (e.compareAndSet(false, true)) {
            AbstractC5030if3.f(f, null, 0, new C8663wE(context, context.getApplicationContext().getResources(), null), 3);
        }
    }
}
