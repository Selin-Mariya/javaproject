import React, { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { useAuth } from '../contexts/AuthContext';
import axios from 'axios';

const JobDetails = () => {
  const { id } = useParams();
  const { user } = useAuth();
  const navigate = useNavigate();
  const [job, setJob] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [applying, setApplying] = useState(false);

  useEffect(() => {
    fetchJob();
  }, [id]);

  const fetchJob = async () => {
    try {
      const response = await axios.get(`http://localhost:8080/api/jobs/${id}`);
      setJob(response.data.data);
    } catch (error) {
      setError('Failed to fetch job details');
      console.error('Error fetching job:', error);
    } finally {
      setLoading(false);
    }
  };

  const handleTakeJob = async () => {
    if (!user) {
      navigate('/login');
      return;
    }

    if (user.role !== 'EMPLOYEE') {
      alert('Only employees can take jobs');
      return;
    }

    setApplying(true);
    try {
      await axios.put(`http://localhost:8080/api/jobs/${id}/assign`);
      alert('Job assigned successfully!');
      navigate('/dashboard');
    } catch (error) {
      alert(error.response?.data?.message || 'Failed to assign job');
    } finally {
      setApplying(false);
    }
  };

  if (loading) {
    return (
      <div className="flex justify-center items-center min-h-screen">
        <div className="animate-spin rounded-full h-32 w-32 border-b-2 border-blue-600"></div>
      </div>
    );
  }

  if (error || !job) {
    return (
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
        <div className="text-center">
          <h2 className="text-2xl font-bold text-red-600">Error</h2>
          <p className="text-gray-600">{error || 'Job not found'}</p>
          <button
            onClick={() => navigate('/jobs')}
            className="mt-4 bg-blue-600 hover:bg-blue-700 text-white px-4 py-2 rounded-md"
          >
            Back to Jobs
          </button>
        </div>
      </div>
    );
  }

  return (
    <div className="max-w-4xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
      <div className="bg-white rounded-lg shadow-lg overflow-hidden">
        <div className="px-6 py-8">
          <div className="flex justify-between items-start mb-6">
            <div>
              <h1 className="text-3xl font-bold text-gray-900">{job.title}</h1>
              <div className="flex items-center mt-2 text-gray-600">
                <svg className="h-5 w-5 mr-2" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                  <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M17.657 16.657L13.414 20.9a1.998 1.998 0 01-2.827 0l-4.244-4.243a8 8 0 1111.314 0z" />
                  <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M15 11a3 3 0 11-6 0 3 3 0 016 0z" />
                </svg>
                {job.location}
              </div>
            </div>
            <div className="text-right">
              <div className="text-3xl font-bold text-green-600">${job.pay}</div>
              <div className="text-sm text-gray-500">Pay</div>
            </div>
          </div>

          {job.category && (
            <div className="mb-6">
              <span className="inline-flex items-center px-3 py-1 rounded-full text-sm font-medium bg-blue-100 text-blue-800">
                {job.category}
              </span>
            </div>
          )}

          <div className="mb-6">
            <h2 className="text-xl font-semibold text-gray-900 mb-3">Job Description</h2>
            <div className="prose max-w-none">
              <p className="text-gray-700 whitespace-pre-wrap">{job.description}</p>
            </div>
          </div>

          <div className="border-t pt-6">
            <div className="flex justify-between items-center">
              <div className="text-sm text-gray-500">
                <p>Posted by: {job.employer?.name}</p>
                <p>Posted on: {new Date(job.createdAt).toLocaleDateString()}</p>
                <p>Status: 
                  <span className={`ml-1 px-2 py-1 rounded-full text-xs font-medium ${
                    job.status === 'OPEN' ? 'bg-green-100 text-green-800' :
                    job.status === 'TAKEN' ? 'bg-yellow-100 text-yellow-800' :
                    'bg-gray-100 text-gray-800'
                  }`}>
                    {job.status}
                  </span>
                </p>
              </div>
              
              <div className="flex space-x-4">
                <button
                  onClick={() => navigate('/jobs')}
                  className="bg-gray-600 hover:bg-gray-700 text-white px-4 py-2 rounded-md text-sm font-medium"
                >
                  Back to Jobs
                </button>
                
                {user && user.role === 'EMPLOYEE' && job.status === 'OPEN' && (
                  <button
                    onClick={handleTakeJob}
                    disabled={applying}
                    className="bg-blue-600 hover:bg-blue-700 disabled:bg-blue-400 text-white px-4 py-2 rounded-md text-sm font-medium"
                  >
                    {applying ? 'Taking Job...' : 'Take This Job'}
                  </button>
                )}
                
                {!user && (
                  <button
                    onClick={() => navigate('/login')}
                    className="bg-blue-600 hover:bg-blue-700 text-white px-4 py-2 rounded-md text-sm font-medium"
                  >
                    Login to Apply
                  </button>
                )}
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
};

export default JobDetails;
