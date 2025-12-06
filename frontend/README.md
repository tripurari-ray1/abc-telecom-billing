# ABC Telecom Postpaid Billing System - Frontend

A modern React + TypeScript frontend for the ABC Telecom Postpaid Billing System.

## Features

- **User Authentication**: Login and registration with JWT tokens
- **Dashboard**: Real-time statistics and key metrics
- **Invoice Management**: View and manage customer invoices
- **Payment Processing**: Track and process payments
- **Responsive Design**: Mobile-friendly interface
- **Internationalization**: Support for English and Arabic
- **State Management**: Zustand for efficient state handling

## Technology Stack

- React 18
- TypeScript 5
- Vite
- React Router v6
- Axios
- Zustand
- i18next for internationalization

## Prerequisites

- Node.js 18+
- npm or yarn
- Backend API running on http://localhost:8080

## Installation

1. Clone the repository:
```bash
git clone https://github.com/tripurari-ray1/abc-telecom-billing.git
cd abc-telecom-billing/frontend
```

2. Install dependencies:
```bash
npm install
```

3. Configure environment variables:
```bash
cp .env.example .env
# Edit .env with your API URL
```

4. Start the development server:
```bash
npm run dev
```

The application will be available at `http://localhost:5173`

## Available Scripts

- `npm run dev` - Start development server
- `npm run build` - Build for production
- `npm run preview` - Preview production build
- `npm run lint` - Run ESLint
- `npm run type-check` - Run TypeScript type checking

## Project Structure

```
frontend/
├── src/
│   ├── pages/
│   │   ├── Login.tsx
│   │   ├── Register.tsx
│   │   └── Dashboard.tsx
│   ├── components/
│   │   └── ProtectedRoute.tsx
│   ├── layouts/
│   │   └── AppLayout.tsx
│   ├── hooks/
│   │   ├── useAuth.ts
│   │   ├── useUsers.ts
│   │   ├── useInvoices.ts
│   │   └── useToast.tsx
│   ├── services/
│   │   └── api.ts
│   ├── store/
│   │   └── auth.ts
│   ├── i18n/
│   │   ├── config.ts
│   │   ├── en.json
│   │   └── ar.json
│   ├── styles/
│   ├── types/
│   ├── App.tsx
│   ├── main.tsx
│   └── index.css
├── public/
├── index.html
├── package.json
├── vite.config.ts
├── tsconfig.json
└── README.md
```

## API Integration

The frontend communicates with the backend API at the base URL configured in `.env`. All API calls are made through the `api.ts` service file which includes:

- Request/response interceptors
- Automatic token injection
- Error handling
- Automatic logout on 401 responses

## Authentication Flow

1. User registers or logs in
2. Backend returns JWT token
3. Token is stored in localStorage
4. Token is automatically included in all API requests
5. Protected routes check authentication status
6. On token expiration, user is redirected to login

## Styling

The application uses CSS with a modern design system:
- CSS Grid and Flexbox for layout
- CSS variables for theming
- Responsive breakpoints for mobile devices
- Gradients and shadows for visual depth

## Internationalization

Supports multiple languages:
- English (en)
- Arabic (ar)

To switch languages, call:
```typescript
i18n.changeLanguage('ar');
```

## Building for Production

```bash
npm run build
```

This creates an optimized build in the `dist` folder ready for deployment.

## License

This project is licensed under the Apache License 2.0 - see the LICENSE file for details.

## Support

For support, email support@abctelecom.com
