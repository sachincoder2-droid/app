package defpackage;

import android.os.Build;
import android.text.StaticLayout;

/* JADX INFO: renamed from: jm2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5328jm2 implements InterfaceC6668om2 {
    @Override // defpackage.InterfaceC6668om2
    public StaticLayout a(C6936pm2 c6936pm2) {
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(c6936pm2.a, c6936pm2.b, c6936pm2.c, c6936pm2.d, c6936pm2.e);
        builderObtain.setTextDirection(c6936pm2.f);
        builderObtain.setAlignment(c6936pm2.g);
        builderObtain.setMaxLines(c6936pm2.h);
        builderObtain.setEllipsize(c6936pm2.i);
        builderObtain.setEllipsizedWidth(c6936pm2.j);
        builderObtain.setLineSpacing(c6936pm2.l, c6936pm2.k);
        builderObtain.setIncludePad(c6936pm2.n);
        builderObtain.setBreakStrategy(c6936pm2.p);
        builderObtain.setHyphenationFrequency(c6936pm2.s);
        builderObtain.setIndents(c6936pm2.t, c6936pm2.u);
        int i = Build.VERSION.SDK_INT;
        AbstractC5596km2.a(builderObtain, c6936pm2.m);
        if (i >= 28) {
            AbstractC5864lm2.a(builderObtain, c6936pm2.o);
        }
        if (i >= 33) {
            AbstractC6400nm2.b(builderObtain, c6936pm2.q, c6936pm2.r);
        }
        return builderObtain.build();
    }
}
