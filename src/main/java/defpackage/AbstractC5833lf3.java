package defpackage;

import android.graphics.Paint;
import android.text.Layout;

/* JADX INFO: renamed from: lf3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5833lf3 {
    public static C6986pz0 a;

    public static void a(StringBuilder sb, String str, String str2) {
        String strF = AbstractC6369nf3.f(str2);
        if (strF.length() > 0) {
            sb.append(str);
            sb.append(": ");
            sb.append(strF);
            sb.append('\n');
        }
    }

    public static String b(C5625ku c5625ku) {
        if (c5625ku == null) {
            return "BUSINESS PROFILE: none saved. Write generically and do not invent a business name, prices, offers or contact details.";
        }
        String str = c5625ku.b;
        if (AbstractC8011tn2.o(str)) {
            return "BUSINESS PROFILE: none saved. Write generically and do not invent a business name, prices, offers or contact details.";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("BUSINESS PROFILE (approved facts — the only claims you may make):\n");
        a(sb, "Name", str);
        a(sb, "Type", c5625ku.c);
        a(sb, "Location", c5625ku.d);
        a(sb, "Target audience", c5625ku.e);
        a(sb, "Services/products", AbstractC6552oM.Q(c5625ku.f, "; ", null, null, null, 62));
        a(sb, "USPs", AbstractC6552oM.Q(c5625ku.g, "; ", null, null, null, 62));
        a(sb, "Current offers", AbstractC6552oM.Q(c5625ku.i, "; ", null, null, null, 62));
        a(sb, "FAQs", AbstractC6552oM.Q(c5625ku.j, " | ", null, null, null, 62));
        a(sb, "Brand tone", c5625ku.h);
        a(sb, "Handle", c5625ku.k);
        a(sb, "Phone/WhatsApp", c5625ku.o);
        a(sb, "Website", c5625ku.p);
        a(sb, "Content pillars", AbstractC6552oM.Q(c5625ku.c(), ", ", null, null, null, 62));
        sb.append("Write the content in: ");
        sb.append(c5625ku.b());
        if (c5625ku.b().equalsIgnoreCase("Hinglish") || c5625ku.b().equalsIgnoreCase("Hindi")) {
            sb.append(" (Roman/Latin script only, never Devanagari)");
        }
        return NK.h(sb, ".\n", "RULES: never invent a price, discount, guarantee, award, statistic, testimonial or contact detail that is not listed above. If a detail is missing, write around it.");
    }

    public static final float c(Layout layout, int i, Paint paint) {
        float fAbs;
        float width;
        float lineLeft = layout.getLineLeft(i);
        C9667zz2 c9667zz2 = JA2.a;
        if (layout.getEllipsisCount(i) <= 0 || layout.getParagraphDirection(i) != 1 || lineLeft >= 0.0f) {
            return 0.0f;
        }
        float fMeasureText = paint.measureText("…") + (layout.getPrimaryHorizontal(layout.getEllipsisStart(i) + layout.getLineStart(i)) - lineLeft);
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i);
        if ((paragraphAlignment == null ? -1 : AbstractC2182Uz0.a[paragraphAlignment.ordinal()]) == 1) {
            fAbs = Math.abs(lineLeft);
            width = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            fAbs = Math.abs(lineLeft);
            width = layout.getWidth() - fMeasureText;
        }
        return width + fAbs;
    }

    public static final float d(Layout layout, int i, Paint paint) {
        float width;
        float width2;
        C9667zz2 c9667zz2 = JA2.a;
        if (layout.getEllipsisCount(i) <= 0) {
            return 0.0f;
        }
        if (layout.getParagraphDirection(i) != -1 || layout.getWidth() >= layout.getLineRight(i)) {
            return 0.0f;
        }
        float fMeasureText = paint.measureText("…") + (layout.getLineRight(i) - layout.getPrimaryHorizontal(layout.getEllipsisStart(i) + layout.getLineStart(i)));
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i);
        if ((paragraphAlignment != null ? AbstractC2182Uz0.a[paragraphAlignment.ordinal()] : -1) == 1) {
            width = layout.getWidth() - layout.getLineRight(i);
            width2 = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            width = layout.getWidth() - layout.getLineRight(i);
            width2 = layout.getWidth() - fMeasureText;
        }
        return width - width2;
    }
}
