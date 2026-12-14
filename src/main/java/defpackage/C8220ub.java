package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import android.text.SegmentFinder;

/* JADX INFO: renamed from: ub, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8220ub {
    public static final C8220ub a = new C8220ub();

    /* JADX WARN: Type inference failed for: r0v2, types: [tb] */
    public final int[] a(EA2 ea2, RectF rectF, int i, final InterfaceC0555Fi0 interfaceC0555Fi0) {
        SegmentFinder segmentFinderF;
        if (i == 1) {
            segmentFinderF = C6896pe.a.a(new RA0(ea2.f.getText(), ea2.j(), false, 20));
        } else {
            AbstractC7684sb.l();
            segmentFinderF = AbstractC7684sb.f(AbstractC7684sb.e(ea2.f.getText(), ea2.a));
        }
        return ea2.f.getRangeForRect(rectF, segmentFinderF, new Layout.TextInclusionStrategy() { // from class: tb
            @Override // android.text.Layout.TextInclusionStrategy
            public final boolean isSegmentInside(RectF rectF2, RectF rectF3) {
                return ((Boolean) interfaceC0555Fi0.j(rectF2, rectF3)).booleanValue();
            }
        });
    }
}
