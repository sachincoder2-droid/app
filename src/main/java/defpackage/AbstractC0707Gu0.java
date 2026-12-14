package defpackage;

/* JADX INFO: renamed from: Gu0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0707Gu0 {
    public static final boolean a(int i) {
        return i == 2 || i == 3 || i == 4 || i == 7 || i == 8 || i == 13 || i == 14;
    }

    public static /* synthetic */ String b(int i) {
        switch (i) {
            case 1:
                return "campaign_plan";
            case 2:
                return "post";
            case 3:
                return "reel_script";
            case 4:
                return "carousel";
            case 5:
                return "repurpose";
            case 6:
                return "calendar";
            case 7:
                return "expand";
            case 8:
                return "blog_brief";
            case 9:
                return "seo_audit";
            case 10:
                return "keyword_research";
            case 11:
                return "competitor_research";
            case 12:
                return "trend_research";
            case TYPE_UINT32_VALUE:
                return "review_reply";
            case TYPE_ENUM_VALUE:
                return "review_themes";
            case TYPE_SFIXED32_VALUE:
                return "ads_plan";
            case 16:
                return "landing_page";
            case TYPE_SINT32_VALUE:
                return "n8n_workflow";
            case TYPE_SINT64_VALUE:
                return "kpi_summary";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String c(int i) {
        if (i == 1) {
            return "unknown";
        }
        if (i == 2) {
            return "claimed";
        }
        if (i == 3) {
            return "confirmed";
        }
        if (i == 4) {
            return "none";
        }
        throw null;
    }

    public static /* synthetic */ String d(int i) {
        switch (i) {
            case 1:
                return "none";
            case 2:
                return "wait";
            case 3:
                return "words";
            case 4:
                return "stop";
            case 5:
                return "new_reply";
            case 6:
                return "too_late";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String e(int i) {
        switch (i) {
            case 1:
                return "Marketing plan";
            case 2:
                return "Post";
            case 3:
                return "Reel script";
            case 4:
                return "Carousel";
            case 5:
                return "Repurpose";
            case 6:
                return "Content calendar";
            case 7:
                return "Content";
            case 8:
                return "Blog brief";
            case 9:
                return "SEO audit";
            case 10:
                return "Keyword research";
            case 11:
                return "Competitor research";
            case 12:
                return "Trend ideas";
            case TYPE_UINT32_VALUE:
                return "Review reply";
            case TYPE_ENUM_VALUE:
                return "Review themes";
            case TYPE_SFIXED32_VALUE:
                return "Ads plan";
            case 16:
                return "Landing page brief";
            case TYPE_SINT32_VALUE:
                return "n8n workflow";
            case TYPE_SINT64_VALUE:
                return "Marketing numbers";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String f(int i) {
        if (i == 1) {
            return "High";
        }
        if (i == 2) {
            return "Medium";
        }
        if (i == 3) {
            return "Low";
        }
        throw null;
    }

    public static /* synthetic */ String g(int i) {
        switch (i) {
            case 1:
                return "oem_kill";
            case 2:
                return "low_memory";
            case 3:
                return "signaled";
            case 4:
                return "excessive_resource";
            case 5:
                return "system_other";
            case 6:
                return "user_swipe";
            case 7:
                return "force_stop";
            case 8:
                return "user_other";
            case 9:
                return "permission";
            case 10:
                return "update";
            case 11:
                return "crash";
            case 12:
                return "exit_self";
            case TYPE_UINT32_VALUE:
                return "unknown";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String h(int i) {
        switch (i) {
            case 1:
                return "auto";
            case 2:
                return "tap";
            case 3:
                return "wake";
            case 4:
                return "button";
            case 5:
                return "assist";
            case 6:
                return "other";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String i(int i) {
        if (i == 1) {
            return "keep";
        }
        if (i == 2) {
            return "low_conf";
        }
        if (i == 3) {
            return "far";
        }
        throw null;
    }

    public static int j(int i, int i2, int i3) {
        return (AbstractC0094Ax.C(i) + i2) * i3;
    }

    public static C2974b0 k(C5954m70 c5954m70, C5954m70 c5954m71) {
        c5954m70.getClass();
        return new C2974b0(c5954m71, 0);
    }

    public static String l(int i, String str, String str2, String str3) {
        return str + str2 + i + str3;
    }

    public static void m(int i, int i2, int i3, int i4, int i5) {
        Fg3.a(i);
        Fg3.a(i2);
        Fg3.a(i3);
        Fg3.a(i4);
        Fg3.a(i5);
    }

    public static /* synthetic */ void n(NU nu) {
        if (nu != null) {
            throw new ClassCastException();
        }
    }

    public static /* synthetic */ void o(Object obj) {
        throw new ClassCastException();
    }

    public static void p(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
    }

    public static int q(int i, int i2, int i3) {
        return (Integer.hashCode(i) + i2) * i3;
    }

    public static /* synthetic */ String r(int i) {
        if (i == 1) {
            return "IMAGES";
        }
        if (i == 2) {
            return "CHAT";
        }
        throw null;
    }

    public static /* synthetic */ String s(int i) {
        if (i == 1) {
            return "DONE";
        }
        if (i == 2) {
            return "STOPPED";
        }
        if (i == 3) {
            return "UNKNOWN";
        }
        if (i == 4) {
            return "NOT_DONE";
        }
        throw null;
    }

    public static /* synthetic */ String t(int i) {
        if (i == 1) {
            return "Measuring";
        }
        if (i == 2) {
            return "LookaheadMeasuring";
        }
        if (i == 3) {
            return "LayingOut";
        }
        if (i != 4) {
            return i != 5 ? "null" : "Idle";
        }
        return "LookaheadLayingOut";
    }

    public static /* synthetic */ String u(int i) {
        switch (i) {
            case 1:
                return "PLAN";
            case 2:
                return "POST";
            case 3:
                return "REEL";
            case 4:
                return "CAROUSEL";
            case 5:
                return "REPURPOSE";
            case 6:
                return "CALENDAR";
            case 7:
                return "EXPAND";
            case 8:
                return "BLOG";
            case 9:
                return "SEO";
            case 10:
                return "KEYWORDS";
            case 11:
                return "COMPETITORS";
            case 12:
                return "TRENDS";
            case TYPE_UINT32_VALUE:
                return "REVIEW";
            case TYPE_ENUM_VALUE:
                return "REVIEW_THEMES";
            case TYPE_SFIXED32_VALUE:
                return "ADS";
            case 16:
                return "LANDING";
            case TYPE_SINT32_VALUE:
                return "N8N";
            case TYPE_SINT64_VALUE:
                return "KPI_SUMMARY";
            default:
                return "null";
        }
    }
}
