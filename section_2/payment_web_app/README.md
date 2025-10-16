# Payment Web App

A modern Angular payment processing application built with Angular 20.3.0 and Bootstrap 5.3.8. This application provides a comprehensive payment interface with WebSocket integration for real-time payment processing.

## Project Structure

```
payment_web_app/
├── src/
│   ├── app/
│   │   ├── core/           # Core services and utilities
│   │   ├── payment/        # Payment-related components
│   │   ├── shared/         # Shared components and modules
│   │   ├── app.config.ts   # Application configuration
│   │   ├── app.routes.ts   # Application routing
│   │   └── app.html        # Main application template
│   ├── assets/             # Static assets
│   └── index.html          # Main HTML file
├── public/                 # Public assets
└── dist/                   # Build output directory
```

## Features

- **Payment Processing**: Complete payment workflow implementation
- **Bootstrap Integration**: Responsive UI with Bootstrap 5.3.8 and ng-bootstrap
- **WebSocket Support**: Real-time payment status updates
- **Angular 20**: Latest Angular features and performance improvements
- **TypeScript**: Full TypeScript support with strict type checking

## Prerequisites

- Node.js (version 18 or higher)
- npm or yarn package manager
- Angular CLI 20.3.5

## Installation

1. Clone the repository:
```bash
git clone <repository-url>
cd payment_web_app
```

2. Install dependencies:
```bash
npm install
```

## Development

### Development Server

Start the development server:
```bash
npm start
# or
ng serve
```

Navigate to `http://localhost:4200/`. The application will automatically reload when you change any source files.

### Available Scripts

- `npm start` - Start development server
- `npm run build` - Build the project for production
- `npm run watch` - Build in watch mode for development
- `npm test` - Run unit tests

## Building

### Development Build
```bash
ng build --configuration development
```

### Production Build
```bash
ng build
```

Build artifacts will be stored in the `dist/` directory.

## Testing

### Unit Tests
Run unit tests with Karma:
```bash
ng test
```

### Code Coverage
Generate test coverage report:
```bash
ng test --code-coverage
```

## Code Quality

This project uses Prettier for code formatting with the following configuration:
- Print width: 100 characters
- Single quotes for strings
- Angular parser for HTML files

Format code:
```bash
npx prettier --write .
```

## Dependencies

### Core Dependencies
- **Angular 20.3.0**: Latest Angular framework
- **Bootstrap 5.3.8**: CSS framework for responsive design
- **ng-bootstrap 19.0.1**: Bootstrap components for Angular
- **RxJS 7.8.0**: Reactive programming library

### Development Dependencies
- **TypeScript 5.9.2**: TypeScript compiler
- **Karma & Jasmine**: Testing framework
- **Angular CLI 20.3.5**: Development tools

## Browser Support

This application supports all modern browsers that are compatible with Angular 20.

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Run tests and ensure code quality
5. Submit a pull request

## License

This project is private and proprietary.
