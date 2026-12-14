package defpackage;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: renamed from: nU1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C6318nU1 extends AbstractC1362Nc0 {
    public static final C0516Ey1 e;
    public final ClassLoader b;
    public final AbstractC1362Nc0 c = AbstractC1362Nc0.a;
    public final C3208br2 d = new C3208br2(new C4956iO1(this, 2));

    static {
        String str = C0516Ey1.P;
        e = C7057qE0.m("/", false);
    }

    public C6318nU1(ClassLoader classLoader) {
        this.b = classLoader;
    }

    @Override // defpackage.AbstractC1362Nc0
    public final void a(C0516Ey1 c0516Ey1, C0516Ey1 c0516Ey2) throws IOException {
        throw new IOException(this + " is read-only");
    }

    @Override // defpackage.AbstractC1362Nc0
    public final void b(C0516Ey1 c0516Ey1) throws IOException {
        throw new IOException(this + " is read-only");
    }

    @Override // defpackage.AbstractC1362Nc0
    public final void c(C0516Ey1 c0516Ey1) throws IOException {
        throw new IOException(this + " is read-only");
    }

    @Override // defpackage.AbstractC1362Nc0
    public final Z70 e(C0516Ey1 c0516Ey1) {
        if (!C7592sE0.d(c0516Ey1)) {
            return null;
        }
        C0516Ey1 c0516Ey2 = e;
        c0516Ey2.getClass();
        String strP = AbstractC3240c.b(c0516Ey2, c0516Ey1, true).d(c0516Ey2).O.p();
        for (C5911ly1 c5911ly1 : (List) this.d.getValue()) {
            Z70 z70E = ((AbstractC1362Nc0) c5911ly1.O).e(((C0516Ey1) c5911ly1.P).e(strP));
            if (z70E != null) {
                return z70E;
            }
        }
        return null;
    }

    @Override // defpackage.AbstractC1362Nc0
    public final PE0 f(C0516Ey1 c0516Ey1) throws FileNotFoundException {
        if (!C7592sE0.d(c0516Ey1)) {
            throw new FileNotFoundException("file not found: " + c0516Ey1);
        }
        C0516Ey1 c0516Ey2 = e;
        c0516Ey2.getClass();
        String strP = AbstractC3240c.b(c0516Ey2, c0516Ey1, true).d(c0516Ey2).O.p();
        for (C5911ly1 c5911ly1 : (List) this.d.getValue()) {
            try {
                return ((AbstractC1362Nc0) c5911ly1.O).f(((C0516Ey1) c5911ly1.P).e(strP));
            } catch (FileNotFoundException unused) {
            }
        }
        throw new FileNotFoundException("file not found: " + c0516Ey1);
    }

    @Override // defpackage.AbstractC1362Nc0
    public final PE0 g(C0516Ey1 c0516Ey1) throws IOException {
        throw new IOException("resources are not writable");
    }

    @Override // defpackage.AbstractC1362Nc0
    public final InterfaceC6656oj2 h(C0516Ey1 c0516Ey1) throws FileNotFoundException {
        if (!C7592sE0.d(c0516Ey1)) {
            throw new FileNotFoundException("file not found: " + c0516Ey1);
        }
        C0516Ey1 c0516Ey2 = e;
        c0516Ey2.getClass();
        InputStream resourceAsStream = this.b.getResourceAsStream(AbstractC3240c.b(c0516Ey2, c0516Ey1, false).d(c0516Ey2).O.p());
        if (resourceAsStream != null) {
            Logger logger = AbstractC6951pq1.a;
            return new C2217Vi(1, resourceAsStream, new PB2());
        }
        throw new FileNotFoundException("file not found: " + c0516Ey1);
    }
}
