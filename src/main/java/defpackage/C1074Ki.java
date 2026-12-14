package defpackage;

import android.graphics.RectF;
import android.util.Rational;
import java.io.Serializable;
import java.util.Comparator;
import java.util.HashMap;

/* JADX INFO: renamed from: Ki, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1074Ki implements Comparator {
    public final /* synthetic */ int a = 1;
    public final Object b;
    public final Serializable c;

    public C1074Ki(G30 g30, HashMap map) {
        this.b = g30;
        this.c = map;
    }

    public static float a(RectF rectF, RectF rectF2) {
        return (rectF.width() < rectF2.width() ? rectF.width() : rectF2.width()) * (rectF.height() < rectF2.height() ? rectF.height() : rectF2.height());
    }

    public RectF b(Rational rational) {
        float fFloatValue = rational.floatValue();
        Rational rational2 = (Rational) this.c;
        if (fFloatValue == rational2.floatValue()) {
            return new RectF(0.0f, 0.0f, rational2.getNumerator(), rational2.getDenominator());
        }
        return rational.floatValue() > rational2.floatValue() ? new RectF(0.0f, 0.0f, rational2.getNumerator(), (rational.getDenominator() * rational2.getNumerator()) / rational.getNumerator()) : new RectF(0.0f, 0.0f, (rational.getNumerator() * rational2.getDenominator()) / rational.getDenominator(), rational2.getDenominator());
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Rational rational = (Rational) obj;
                Rational rational2 = (Rational) obj2;
                boolean z = false;
                if (rational.equals(rational2)) {
                    return 0;
                }
                RectF rectFB = b(rational);
                RectF rectFB2 = b(rational2);
                RectF rectF = (RectF) this.b;
                boolean z2 = rectFB.width() >= rectF.width() && rectFB.height() >= rectF.height();
                if (rectFB2.width() >= rectF.width() && rectFB2.height() >= rectF.height()) {
                    z = true;
                }
                if (z2 && z) {
                    return (int) Math.signum((rectFB.height() * rectFB.width()) - (rectFB2.height() * rectFB2.width()));
                }
                if (z2) {
                    return -1;
                }
                if (z) {
                    return 1;
                }
                return -((int) Math.signum(a(rectFB, rectF) - a(rectFB2, rectF)));
            default:
                int iCompare = ((Comparator) this.b).compare(obj, obj2);
                if (iCompare != 0) {
                    return iCompare;
                }
                HashMap map = (HashMap) this.c;
                return B52.c(Long.valueOf(((C8164uN0) map.get((String) obj2)).c), Long.valueOf(((C8164uN0) map.get((String) obj)).c));
        }
    }

    public C1074Ki(Rational rational, Rational rational2) {
        this.c = rational2 == null ? new Rational(4, 3) : rational2;
        this.b = b(rational);
    }
}
