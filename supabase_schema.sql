-- ============================================================
-- ROSHANI TECHNOLOGIES - SUPABASE POSTGRESQL DATABASE SCHEMA
-- Execute this script in Supabase Dashboard -> SQL Editor
-- Project URL: https://onutdltroanmqwiljlhl.supabase.co
-- ============================================================

-- 1. Inquiries Table
CREATE TABLE IF NOT EXISTS public.inquiries (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name TEXT NOT NULL,
    phone TEXT NOT NULL,
    email TEXT,
    subject TEXT NOT NULL,
    message TEXT,
    source TEXT DEFAULT 'App',
    status TEXT DEFAULT 'new',
    created_at TIMESTAMPTZ DEFAULT NOW()
);

-- Enable RLS for Inquiries
ALTER TABLE public.inquiries ENABLE ROW LEVEL SECURITY;

-- Public can insert inquiries
CREATE POLICY "Public insert inquiries" ON public.inquiries
    FOR INSERT WITH CHECK (true);

-- Only authenticated users/service role can read inquiries
CREATE POLICY "Read inquiries" ON public.inquiries
    FOR SELECT USING (auth.role() = 'authenticated' OR auth.role() = 'service_role');


-- 2. Courses Table
CREATE TABLE IF NOT EXISTS public.courses (
    id TEXT PRIMARY KEY,
    title TEXT NOT NULL,
    category TEXT NOT NULL,
    duration TEXT NOT NULL,
    mode TEXT NOT NULL,
    level TEXT NOT NULL,
    description TEXT NOT NULL,
    tools_covered TEXT[] DEFAULT '{}',
    syllabus_topics TEXT[] DEFAULT '{}',
    created_at TIMESTAMPTZ DEFAULT NOW()
);

ALTER TABLE public.courses ENABLE ROW LEVEL SECURITY;
CREATE POLICY "Public read courses" ON public.courses FOR SELECT USING (true);


-- 3. Software Catalog Table
CREATE TABLE IF NOT EXISTS public.software (
    id TEXT PRIMARY KEY,
    name TEXT NOT NULL,
    category TEXT NOT NULL,
    description TEXT NOT NULL,
    highlights TEXT[] DEFAULT '{}',
    icon_name TEXT DEFAULT 'Build',
    created_at TIMESTAMPTZ DEFAULT NOW()
);

ALTER TABLE public.software ENABLE ROW LEVEL SECURITY;
CREATE POLICY "Public read software" ON public.software FOR SELECT USING (true);


-- 4. Consultancy Services Table
CREATE TABLE IF NOT EXISTS public.services (
    id TEXT PRIMARY KEY,
    title TEXT NOT NULL,
    short_desc TEXT NOT NULL,
    detailed_desc TEXT NOT NULL,
    key_features TEXT[] DEFAULT '{}',
    icon_name TEXT DEFAULT 'Architecture',
    created_at TIMESTAMPTZ DEFAULT NOW()
);

ALTER TABLE public.services ENABLE ROW LEVEL SECURITY;
CREATE POLICY "Public read services" ON public.services FOR SELECT USING (true);


-- 5. FAQs Table
CREATE TABLE IF NOT EXISTS public.faqs (
    id TEXT PRIMARY KEY,
    question TEXT NOT NULL,
    answer TEXT NOT NULL,
    category TEXT DEFAULT 'General',
    created_at TIMESTAMPTZ DEFAULT NOW()
);

ALTER TABLE public.faqs ENABLE ROW LEVEL SECURITY;
CREATE POLICY "Public read faqs" ON public.faqs FOR SELECT USING (true);


-- 6. Leadership Team Table
CREATE TABLE IF NOT EXISTS public.leadership (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name TEXT NOT NULL,
    role TEXT NOT NULL,
    bio TEXT NOT NULL,
    achievements TEXT NOT NULL,
    created_at TIMESTAMPTZ DEFAULT NOW()
);

ALTER TABLE public.leadership ENABLE ROW LEVEL SECURITY;
CREATE POLICY "Public read leadership" ON public.leadership FOR SELECT USING (true);


-- 7. Testimonials Table
CREATE TABLE IF NOT EXISTS public.testimonials (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    student_name TEXT NOT NULL,
    course_or_service TEXT NOT NULL,
    review TEXT NOT NULL,
    rating NUMERIC(2,1) DEFAULT 5.0,
    created_at TIMESTAMPTZ DEFAULT NOW()
);

ALTER TABLE public.testimonials ENABLE ROW LEVEL SECURITY;
CREATE POLICY "Public read testimonials" ON public.testimonials FOR SELECT USING (true);


-- 8. Admins Table
CREATE TABLE IF NOT EXISTS public.admins (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    uid TEXT UNIQUE NOT NULL,
    role TEXT DEFAULT 'admin',
    created_at TIMESTAMPTZ DEFAULT NOW()
);

ALTER TABLE public.admins ENABLE ROW LEVEL SECURITY;
CREATE POLICY "Read admins" ON public.admins FOR SELECT USING (auth.role() = 'authenticated');


-- 9. Quizzes Table
CREATE TABLE IF NOT EXISTS public.quizzes (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    title TEXT NOT NULL,
    category TEXT NOT NULL,
    questions JSONB DEFAULT '[]'::jsonb,
    created_at TIMESTAMPTZ DEFAULT NOW()
);

ALTER TABLE public.quizzes ENABLE ROW LEVEL SECURITY;
CREATE POLICY "Public read quizzes" ON public.quizzes FOR SELECT USING (true);


-- 10. Scores / Leaderboard Table
CREATE TABLE IF NOT EXISTS public.scores (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    quiz_id TEXT NOT NULL,
    quiz_title TEXT NOT NULL,
    student_uid TEXT NOT NULL,
    student_name TEXT NOT NULL,
    score INT NOT NULL,
    max_score INT NOT NULL,
    created_at TIMESTAMPTZ DEFAULT NOW()
);

ALTER TABLE public.scores ENABLE ROW LEVEL SECURITY;
CREATE POLICY "Public read scores" ON public.scores FOR SELECT USING (true);
CREATE POLICY "Insert scores" ON public.scores FOR INSERT WITH CHECK (true);


-- 11. Forum Posts Table
CREATE TABLE IF NOT EXISTS public.posts (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    author_uid TEXT NOT NULL,
    author_name TEXT NOT NULL,
    title TEXT NOT NULL,
    content TEXT NOT NULL,
    report_count INT DEFAULT 0,
    reply_count INT DEFAULT 0,
    created_at TIMESTAMPTZ DEFAULT NOW()
);

ALTER TABLE public.posts ENABLE ROW LEVEL SECURITY;
CREATE POLICY "Public read posts" ON public.posts FOR SELECT USING (true);
CREATE POLICY "Insert posts" ON public.posts FOR INSERT WITH CHECK (true);


-- 12. Forum Replies Table
CREATE TABLE IF NOT EXISTS public.replies (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    post_id UUID REFERENCES public.posts(id) ON DELETE CASCADE,
    author_uid TEXT NOT NULL,
    author_name TEXT NOT NULL,
    content TEXT NOT NULL,
    created_at TIMESTAMPTZ DEFAULT NOW()
);

ALTER TABLE public.replies ENABLE ROW LEVEL SECURITY;
CREATE POLICY "Public read replies" ON public.replies FOR SELECT USING (true);
CREATE POLICY "Insert replies" ON public.replies FOR INSERT WITH CHECK (true);
